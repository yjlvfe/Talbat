package com.example.domain

import com.example.data.model.GroceryCategory
import com.example.data.model.GroceryItem

data class CategoryCartGroup(
    val category: GroceryCategory,
    val items: List<GroceryItem>
)

object ShareFormatter {

    fun formatShoppingList(
        groups: List<CategoryCartGroup>,
        groupedByCategory: Boolean
    ): String {
        val nonEmptyGroups = groups.filter { it.items.isNotEmpty() }
        if (nonEmptyGroups.isEmpty()) return ""

        val sb = StringBuilder()
        sb.append("🛒 *قائمة المقاضي:*")

        if (groupedByCategory) {
            nonEmptyGroups.forEach { group ->
                sb.append("\n\n")
                sb.append("${group.category.emoji} *${group.category.name}:*")
                group.items.forEach { item ->
                    sb.append("\n- ").append(formatItemLine(item))
                }
            }
        } else {
            nonEmptyGroups.flatMap { it.items }.forEach { item ->
                sb.append("\n- ").append(formatItemLine(item))
            }
        }
        return sb.toString()
    }

    fun formatItemLine(item: GroceryItem): String {
        val qty = item.quantity
        val unitText = formatArabicUnit(item.unit, qty)
        val core = if (unitText.isBlank()) {
            "$qty ${item.name}"
        } else {
            "$qty $unitText ${item.name}"
        }
        return if (item.note.isNotBlank()) {
            "$core (${item.note.trim()})"
        } else {
            core
        }
    }

    fun formatArabicUnit(unit: String, quantity: Int): String {
        val clean = unit.trim()
        if (clean.isEmpty()) return ""
        return when (clean) {
            "حبة" -> if (quantity in 3..10) "حبات" else "حبة"
            "علبة" -> if (quantity in 3..10) "علب" else "علبة"
            "كيس" -> if (quantity in 3..10) "أكياس" else "كيس"
            "ربطة" -> if (quantity in 3..10) "ربطات" else "ربطة"
            "كرتون" -> if (quantity in 3..10) "كراتين" else "كرتون"
            else -> clean
        }
    }
}
