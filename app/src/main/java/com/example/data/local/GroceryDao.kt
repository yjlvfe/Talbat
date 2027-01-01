package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.data.SeedCategory
import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface GroceryDao {
    @Query("SELECT * FROM categories ORDER BY sortOrder ASC, id ASC")
    fun observeCategories(): Flow<List<GroceryCategory>>

    @Query("SELECT * FROM grocery_items ORDER BY categoryId ASC, sortOrder ASC, id ASC")
    fun observeAllItems(): Flow<List<GroceryItem>>

    @Query("SELECT * FROM categories ORDER BY sortOrder ASC, id ASC")
    suspend fun getAllCategoriesOnce(): List<GroceryCategory>

    @Query("SELECT * FROM grocery_items WHERE categoryId = :categoryId")
    suspend fun getItemsByCategoryOnce(categoryId: Long): List<GroceryItem>

    @Query("SELECT COALESCE(MAX(sortOrder), -1) FROM categories")
    suspend fun getMaxCategorySortOrder(): Int

    @Query("SELECT COALESCE(MAX(sortOrder), -1) FROM grocery_items WHERE categoryId = :categoryId")
    suspend fun getMaxItemSortOrder(categoryId: Long): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategory(category: GroceryCategory): Long

    @Update
    suspend fun updateCategory(category: GroceryCategory)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<GroceryItem>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: GroceryItem): Long

    @Update
    suspend fun updateItem(item: GroceryItem)

    @Delete
    suspend fun deleteItem(item: GroceryItem)

    @Delete
    suspend fun deleteCategory(category: GroceryCategory)

    @Query("UPDATE grocery_items SET quantity = :quantity WHERE id = :itemId")
    suspend fun updateQuantity(itemId: Long, quantity: Int)

    @Query("UPDATE grocery_items SET unit = :unit WHERE id = :itemId")
    suspend fun updateUnit(itemId: Long, unit: String)

    @Query("UPDATE grocery_items SET note = :note WHERE id = :itemId")
    suspend fun updateNote(itemId: Long, note: String)

    @Query("UPDATE grocery_items SET quantity = 0, note = '' WHERE id = :itemId")
    suspend fun removeItemFromCart(itemId: Long)

    @Query("UPDATE grocery_items SET quantity = 0")
    suspend fun clearCartQuantities()

    @Query("DELETE FROM grocery_items WHERE categoryId = :categoryId AND name = :name AND isCustom = 0")
    suspend fun deleteDefaultItemByName(categoryId: Long, name: String)

    @Transaction
    suspend fun syncDefaultCatalog(seedCategories: List<SeedCategory>) {
        val existingCategories = getAllCategoriesOnce().associateBy { it.name }.toMutableMap()

        existingCategories["البهارات والمشروبات"]?.let { spiceCat ->
            deleteDefaultItemByName(spiceCat.id, "دقة")
            deleteDefaultItemByName(spiceCat.id, "هرد (كركم)")
        }

        seedCategories.forEachIndexed { catIndex, seedCat ->
            val existingCat = existingCategories[seedCat.name]
            val categoryId = if (existingCat != null) {
                if (existingCat.emoji != seedCat.emoji || existingCat.sortOrder != catIndex) {
                    updateCategory(existingCat.copy(emoji = seedCat.emoji, sortOrder = catIndex))
                }
                existingCat.id
            } else {
                insertCategory(
                    GroceryCategory(
                        name = seedCat.name,
                        emoji = seedCat.emoji,
                        sortOrder = catIndex,
                        isCustom = false
                    )
                )
            }

            val existingItems = getItemsByCategoryOnce(categoryId)
            val existingByName = existingItems.associateBy { it.name }
            val itemsToInsert = mutableListOf<GroceryItem>()

            seedCat.items.forEachIndexed { itemIndex, seedItem ->
                val found = existingByName[seedItem.name]
                if (found == null) {
                    itemsToInsert.add(
                        GroceryItem(
                            categoryId = categoryId,
                            name = seedItem.name,
                            quantity = 0,
                            unit = "",
                            note = "",
                            sortOrder = itemIndex,
                            isCustom = false,
                            iconEmoji = seedItem.emoji,
                            badgeText = seedItem.badge,
                            artKey = seedItem.artKey
                        )
                    )
                } else if (!found.isCustom) {
                    val needsUpdate = found.iconEmoji != seedItem.emoji ||
                        found.badgeText != seedItem.badge ||
                        found.sortOrder != itemIndex ||
                        found.artKey != seedItem.artKey

                    if (needsUpdate) {
                        updateItem(
                            found.copy(
                                iconEmoji = seedItem.emoji,
                                badgeText = seedItem.badge,
                                sortOrder = itemIndex,
                                artKey = seedItem.artKey
                            )
                        )
                    }
                }
            }

            if (itemsToInsert.isNotEmpty()) {
                insertItems(itemsToInsert)
            }
        }
    }
}
