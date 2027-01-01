package com.example.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "grocery_items",
    foreignKeys = [
        ForeignKey(
            entity = GroceryCategory::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["categoryId"])]
)
data class GroceryItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val categoryId: Long,
    val name: String,
    val quantity: Int = 0,
    val unit: String = "",
    val note: String = "",
    val sortOrder: Int = 0,
    val isCustom: Boolean = false,
    val iconEmoji: String = "🛍️",
    val badgeText: String = "",
    val artKey: String = ""
)

object GroceryUnits {
    val ALL_UNITS: List<String> = listOf(
        "",
        "حبة",
        "كيلو",
        "علبة",
        "كيس",
        "ربطة",
        "كرتون"
    )

    val QUICK_NOTE_SUGGESTIONS: List<String> = listOf(
        "لو فيه عرض",
        "نوع ثاني",
        "طازج",
        "حجم كبير",
        "حجم صغير",
        "الأصلي"
    )

    val CATEGORY_EMOJIS: List<String> = listOf(
        "🥬", "🍎", "🥩", "🥛", "🛒", "🥫", "☕", "🧴", "💊",
        "🥖", "🍿", "🧀", "🍫", "🧊", "🍽️", "🧺", "👶", "📦"
    )

    val ITEM_EMOJIS: List<String> = listOf(
        "🍅", "🥔", "🥒", "🥕", "🥬", "🍋", "🍎", "🍌", "🍊", "🥭",
        "🍉", "🍓", "🥩", "🍗", "🐟", "🍤", "🥚", "🥛", "🧀", "🧈",
        "🍞", "🥐", "🍚", "🍝", "🫒", "🍯", "🥫", "☕", "🧃", "🍿",
        "🍫", "🥜", "🧴", "🧼", "🧻", "💊", "🪥", "🛍️"
    )
}
