package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem
import com.example.data.repository.GroceryRepository
import com.example.domain.CategoryCartGroup
import com.example.domain.ShareFormatter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppScreen {
    CATALOG,
    CART
}

data class CategorySection(
    val category: GroceryCategory,
    val items: List<GroceryItem>
)

data class MaqadiUiState(
    val isLoading: Boolean = true,
    val currentScreen: AppScreen = AppScreen.CATALOG,
    val categories: List<GroceryCategory> = emptyList(),
    val selectedCategoryId: Long? = null,
    val searchQuery: String = "",
    val visibleSections: List<CategorySection> = emptyList(),
    val categorySelectedCounts: Map<Long, Int> = emptyMap(),
    val cartGroups: List<CategoryCartGroup> = emptyList(),
    val selectedItemsCount: Int = 0,
    val totalPiecesCount: Int = 0,
    val shareGroupedByCategory: Boolean = true,
    val formattedShareMessage: String = ""
)

class MaqadiViewModel(
    private val repository: GroceryRepository
) : ViewModel() {

    private val currentScreen = MutableStateFlow(AppScreen.CATALOG)
    private val selectedCategoryId = MutableStateFlow<Long?>(null)
    private val searchQuery = MutableStateFlow("")

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    private data class FilterState(
        val screen: AppScreen,
        val selectedCategoryId: Long?,
        val searchQuery: String
    )

    private val filterFlow = combine(
        currentScreen,
        selectedCategoryId,
        searchQuery
    ) { screen, catId, query ->
        FilterState(screen, catId, query)
    }

    val uiState: StateFlow<MaqadiUiState> = combine(
        repository.categories,
        repository.allItems,
        repository.shareGroupedByCategory,
        filterFlow
    ) { categories, allItems, groupedShare, filter ->
        val itemsByCategory = allItems.groupBy { it.categoryId }

        val categorySelectedCounts = categories.associate { cat ->
            cat.id to (itemsByCategory[cat.id]?.count { it.quantity > 0 } ?: 0)
        }

        val normalizedQuery = normalizeArabic(filter.searchQuery)
        val activeCategoryId = filter.selectedCategoryId?.takeIf { id ->
            categories.any { it.id == id }
        }

        val visibleSections = categories
            .filter { cat ->
                if (normalizedQuery.isNotEmpty()) {
                    activeCategoryId == null || cat.id == activeCategoryId
                } else {
                    activeCategoryId == null || cat.id == activeCategoryId
                }
            }
            .mapNotNull { cat ->
                val catItems = itemsByCategory[cat.id].orEmpty()
                val matchingItems = if (normalizedQuery.isEmpty()) {
                    catItems
                } else {
                    val categoryMatches = normalizeArabic(cat.name).contains(normalizedQuery)
                    if (categoryMatches) {
                        catItems
                    } else {
                        catItems.filter { item ->
                            normalizeArabic(item.name).contains(normalizedQuery) ||
                                normalizeArabic(item.note).contains(normalizedQuery)
                        }
                    }
                }
                if (matchingItems.isEmpty() && normalizedQuery.isNotEmpty()) {
                    null
                } else if (matchingItems.isEmpty() && activeCategoryId == null) {
                    // Show empty custom categories only when explicitly selected or keep visible if custom
                    if (cat.isCustom) CategorySection(cat, emptyList()) else null
                } else {
                    CategorySection(cat, matchingItems)
                }
            }

        val cartGroups = categories.mapNotNull { cat ->
            val selected = itemsByCategory[cat.id].orEmpty().filter { it.quantity > 0 }
            if (selected.isEmpty()) null else CategoryCartGroup(cat, selected)
        }

        val selectedItems = allItems.filter { it.quantity > 0 }
        val formattedMessage = ShareFormatter.formatShoppingList(cartGroups, groupedShare)

        MaqadiUiState(
            isLoading = categories.isEmpty(),
            currentScreen = filter.screen,
            categories = categories,
            selectedCategoryId = activeCategoryId,
            searchQuery = filter.searchQuery,
            visibleSections = visibleSections,
            categorySelectedCounts = categorySelectedCounts,
            cartGroups = cartGroups,
            selectedItemsCount = selectedItems.size,
            totalPiecesCount = selectedItems.sumOf { it.quantity },
            shareGroupedByCategory = groupedShare,
            formattedShareMessage = formattedMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MaqadiUiState()
    )

    fun openCart() {
        currentScreen.value = AppScreen.CART
    }

    fun openCatalog() {
        currentScreen.value = AppScreen.CATALOG
    }

    fun selectCategory(categoryId: Long?) {
        selectedCategoryId.value = categoryId
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun incrementQuantity(item: GroceryItem) {
        viewModelScope.launch {
            repository.setQuantity(item.id, item.quantity + 1)
        }
    }

    fun decrementQuantity(item: GroceryItem) {
        if (item.quantity <= 0) return
        viewModelScope.launch {
            repository.setQuantity(item.id, item.quantity - 1)
        }
    }

    fun updateUnit(item: GroceryItem, unit: String) {
        viewModelScope.launch {
            repository.setUnit(item.id, unit)
        }
    }

    fun updateNote(item: GroceryItem, note: String) {
        viewModelScope.launch {
            repository.setNote(item.id, note)
        }
    }

    fun removeFromCart(item: GroceryItem) {
        viewModelScope.launch {
            repository.removeFromCart(item.id)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart()
        }
    }

    fun addItem(
        categoryId: Long,
        name: String,
        unit: String,
        iconEmoji: String = "",
        initialQuantity: Int = 0
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        viewModelScope.launch {
            repository.addItem(
                categoryId = categoryId,
                name = cleanName,
                unit = unit,
                iconEmoji = iconEmoji,
                initialQuantity = initialQuantity
            )
        }
    }

    fun editItem(
        item: GroceryItem,
        newName: String,
        newCategoryId: Long,
        newUnit: String,
        newIconEmoji: String = item.iconEmoji
    ) {
        val cleanName = newName.trim()
        if (cleanName.isEmpty()) return
        viewModelScope.launch {
            repository.updateItem(
                item.copy(
                    name = cleanName,
                    categoryId = newCategoryId,
                    unit = newUnit,
                    iconEmoji = newIconEmoji.ifBlank { item.iconEmoji }
                )
            )
        }
    }

    fun deleteItem(item: GroceryItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }

    fun addCategory(name: String, emoji: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        viewModelScope.launch {
            val newId = repository.addCategory(cleanName, emoji)
            selectedCategoryId.value = newId
        }
    }

    fun deleteCategory(category: GroceryCategory) {
        viewModelScope.launch {
            if (selectedCategoryId.value == category.id) {
                selectedCategoryId.value = null
            }
            repository.deleteCategory(category)
        }
    }

    fun setShareGroupedByCategory(grouped: Boolean) {
        viewModelScope.launch {
            repository.setShareGroupedByCategory(grouped)
        }
    }

    private fun normalizeArabic(input: String): String {
        if (input.isBlank()) return ""
        return input
            .trim()
            .lowercase()
            .replace('أ', 'ا')
            .replace('إ', 'ا')
            .replace('آ', 'ا')
            .replace('ة', 'ه')
            .replace('ى', 'ي')
            .replace('ؤ', 'و')
            .replace('ئ', 'ي')
            .replace(Regex("[\u064B-\u0652]"), "")
    }
}

class MaqadiViewModelFactory(
    private val repository: GroceryRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MaqadiViewModel::class.java)) {
            return MaqadiViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
