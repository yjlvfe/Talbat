package com.example.data.repository

import com.example.data.DefaultGrocerySeed
import com.example.data.local.GroceryDao
import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem
import com.example.data.preferences.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class GroceryRepository(
    private val dao: GroceryDao,
    private val preferences: UserPreferencesRepository
) {
    val categories: Flow<List<GroceryCategory>> = dao.observeCategories()
    val allItems: Flow<List<GroceryItem>> = dao.observeAllItems()
    val shareGroupedByCategory: Flow<Boolean> = preferences.shareGroupedByCategory

    suspend fun ensureSeeded() {
        dao.syncDefaultCatalog(DefaultGrocerySeed.categories)
    }

    suspend fun setQuantity(itemId: Long, newQuantity: Int) {
        dao.updateQuantity(itemId, newQuantity.coerceAtLeast(0))
    }

    suspend fun setUnit(itemId: Long, unit: String) {
        dao.updateUnit(itemId, unit)
    }

    suspend fun setNote(itemId: Long, note: String) {
        dao.updateNote(itemId, note.trim())
    }

    suspend fun removeFromCart(itemId: Long) {
        dao.removeItemFromCart(itemId)
    }

    suspend fun clearCart() {
        dao.clearCartQuantities()
    }

    suspend fun addItem(
        categoryId: Long,
        name: String,
        unit: String = "",
        iconEmoji: String = "",
        initialQuantity: Int = 0
    ): Long {
        val cleanName = name.trim()
        val nextSort = dao.getMaxItemSortOrder(categoryId) + 1
        val resolvedEmoji = iconEmoji.ifBlank {
            DefaultGrocerySeed.guessEmojiForName(cleanName)
        }
        val resolvedArtKey = DefaultGrocerySeed.guessArtKeyForName(cleanName)
        return dao.insertItem(
            GroceryItem(
                categoryId = categoryId,
                name = cleanName,
                quantity = initialQuantity.coerceAtLeast(0),
                unit = unit,
                note = "",
                sortOrder = nextSort,
                isCustom = true,
                iconEmoji = resolvedEmoji,
                badgeText = "",
                artKey = resolvedArtKey
            )
        )
    }

    suspend fun updateItem(item: GroceryItem) {
        val cleanName = item.name.trim()
        val updatedArtKey = if (item.isCustom) {
            DefaultGrocerySeed.guessArtKeyForName(cleanName).ifBlank { item.artKey }
        } else {
            item.artKey
        }
        dao.updateItem(
            item.copy(
                name = cleanName,
                note = item.note.trim(),
                artKey = updatedArtKey
            )
        )
    }

    suspend fun deleteItem(item: GroceryItem) {
        dao.deleteItem(item)
    }

    suspend fun addCategory(name: String, emoji: String): Long {
        val nextSort = dao.getMaxCategorySortOrder() + 1
        return dao.insertCategory(
            GroceryCategory(
                name = name.trim(),
                emoji = emoji.ifBlank { "📦" },
                sortOrder = nextSort,
                isCustom = true
            )
        )
    }

    suspend fun deleteCategory(category: GroceryCategory) {
        dao.deleteCategory(category)
    }

    suspend fun setShareGroupedByCategory(grouped: Boolean) {
        preferences.setShareGroupedByCategory(grouped)
    }
}
