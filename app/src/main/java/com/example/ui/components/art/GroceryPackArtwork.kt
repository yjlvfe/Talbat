package com.example.ui.components.art

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

internal fun DrawScope.drawGroceryPackArt(artKey: String): Boolean {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val u = minOf(w, h)

    when (artKey) {
        // --- MEATS & FROZEN ---
        "whole_chicken_pack" -> {
            drawGroundShadow()
            // Sealed supermarket poultry bag
            drawRoundRect(
                Brush.verticalGradient(listOf(Color(0xFFE0F2FE), Color(0xFFBAE6FD))),
                Offset(cx - u * 0.28f, cy - u * 0.26f),
                Size(u * 0.56f, u * 0.54f),
                CornerRadius(u * 0.16f)
            )
            // Whole chicken silhouette inside
            drawOval(Color(0xFFFED7AA), Offset(cx - u * 0.19f, cy - u * 0.12f), Size(u * 0.38f, u * 0.28f))
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.12f, cy - u * 0.32f), Size(u * 0.24f, u * 0.08f), CornerRadius(u * 0.03f))
            drawRoundRect(Color(0xFF0369A1), Offset(cx - u * 0.18f, cy + u * 0.08f), Size(u * 0.36f, u * 0.12f), CornerRadius(u * 0.04f))
            return true
        }

        "chicken_liver_tray", "chicken_breast_tray", "chicken_legs_tray",
        "lamb_meat_tray", "camel_meat_tray", "beef_meat_tray", "lamb_liver_tray",
        "minced_chicken_pack" -> {
            drawGroundShadow()
            val meatColor = when (artKey) {
                "chicken_breast_tray", "chicken_legs_tray", "minced_chicken_pack" -> Color(0xFFFCA5A5)
                "chicken_liver_tray", "lamb_liver_tray" -> Color(0xFF7F1D1D)
                else -> Color(0xFFDC2626)
            }
            val accentColor = when (artKey) {
                "chicken_breast_tray", "chicken_legs_tray", "minced_chicken_pack" -> Color(0xFFFEE2E2)
                else -> Color(0xFFFECACA)
            }
            // White foam supermarket tray
            drawRoundRect(Color(0xFFF1F5F9), Offset(cx - u * 0.34f, cy - u * 0.22f), Size(u * 0.68f, u * 0.46f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.34f, cy - u * 0.22f), Size(u * 0.68f, u * 0.46f), CornerRadius(u * 0.10f), style = Stroke(u * 0.02f))
            // Meat cuts inside
            drawOval(meatColor, Offset(cx - u * 0.25f, cy - u * 0.14f), Size(u * 0.26f, u * 0.26f))
            drawOval(meatColor, Offset(cx - u * 0.01f, cy - u * 0.12f), Size(u * 0.26f, u * 0.26f))
            drawLine(accentColor, Offset(cx - u * 0.18f, cy - u * 0.04f), Offset(cx - u * 0.06f, cy + u * 0.06f), u * 0.025f, StrokeCap.Round)
            // Glossy plastic wrap highlight + red butcher sticker
            drawLine(Color.White.copy(alpha = 0.55f), Offset(cx - u * 0.28f, cy - u * 0.16f), Offset(cx - u * 0.10f, cy - u * 0.16f), u * 0.03f, StrokeCap.Round)
            drawRoundRect(Color(0xFFB91C1C), Offset(cx + u * 0.10f, cy - u * 0.18f), Size(u * 0.20f, u * 0.14f), CornerRadius(u * 0.03f))
            return true
        }

        "fish_fillet_pack", "shrimp_pack" -> {
            drawGroundShadow()
            drawSupermarketPouch(Color(0xFF0284C7), Color(0xFF0369A1), Color(0xFFE0F2FE))
            if (artKey == "shrimp_pack") {
                drawArc(Color(0xFFFB7185), 30f, 240f, false, Offset(cx - u * 0.11f, cy - u * 0.06f), Size(u * 0.22f, u * 0.22f), style = Stroke(u * 0.07f, cap = StrokeCap.Round))
            } else {
                drawOval(Color(0xFFF8FAFC), Offset(cx - u * 0.16f, cy - u * 0.02f), Size(u * 0.32f, u * 0.14f))
            }
            return true
        }

        "frozen_fries_bag", "nuggets_bag", "hotdog_pack" -> {
            drawGroundShadow()
            val (c1, c2, badge) = when (artKey) {
                "frozen_fries_bag" -> Triple(Color(0xFFDC2626), Color(0xFF991B1B), Color(0xFFFACC15))
                "nuggets_bag" -> Triple(Color(0xFFEA580C), Color(0xFFC2410C), Color(0xFFFDE047))
                else -> Triple(Color(0xFFE11D48), Color(0xFF9F1239), Color(0xFFFECDD3))
            }
            drawSupermarketPouch(c1, c2, badge)
            if (artKey == "frozen_fries_bag") {
                for (dx in listOf(-0.08f, -0.02f, 0.04f, 0.10f)) {
                    drawRoundRect(Color(0xFFFDE047), Offset(cx + u * dx - u * 0.02f, cy - u * 0.04f), Size(u * 0.04f, u * 0.20f), CornerRadius(u * 0.01f))
                }
            } else {
                drawCircle(Color(0xFFD97706), u * 0.08f, Offset(cx - u * 0.06f, cy + u * 0.06f))
                drawCircle(Color(0xFFF59E0B), u * 0.08f, Offset(cx + u * 0.07f, cy + u * 0.04f))
            }
            return true
        }

        "beef_burger_box", "chicken_burger_box", "kunafa_pack", "samosa_pack", "puff_pastry_pack" -> {
            drawGroundShadow()
            val (bg1, bg2, accent) = when (artKey) {
                "beef_burger_box" -> Triple(Color(0xFFB91C1C), Color(0xFF7F1D1D), Color(0xFFF59E0B))
                "chicken_burger_box" -> Triple(Color(0xFFD97706), Color(0xFF92400E), Color(0xFFFEF08A))
                "kunafa_pack" -> Triple(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFFFEF3C7))
                else -> Triple(Color(0xFF0284C7), Color(0xFF075985), Color(0xFFFDE68A))
            }
            drawRoundRect(Brush.verticalGradient(listOf(bg1, bg2)), Offset(cx - u * 0.30f, cy - u * 0.22f), Size(u * 0.60f, u * 0.46f), CornerRadius(u * 0.08f))
            drawRoundRect(accent, Offset(cx - u * 0.22f, cy - u * 0.12f), Size(u * 0.44f, u * 0.26f), CornerRadius(u * 0.06f))
            return true
        }

        "frozen_molokhia_bag", "frozen_okra_bag", "frozen_peas_bag", "frozen_mix_veg_bag", "frozen_corn_bag" -> {
            drawGroundShadow()
            val vegC = when (artKey) {
                "frozen_corn_bag" -> Color(0xFFFACC15)
                "frozen_mix_veg_bag" -> Color(0xFFFB923C)
                else -> Color(0xFF16A34A)
            }
            drawSupermarketPouch(Color(0xFF0EA5E9), Color(0xFF0369A1), Color(0xFFFFFFFF))
            drawCircle(vegC, u * 0.11f, Offset(cx, cy + u * 0.05f))
            return true
        }

        "ice_cream_tub" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFF472B6), Offset(cx - u * 0.28f, cy - u * 0.20f), Size(u * 0.56f, u * 0.11f), CornerRadius(u * 0.05f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFFDF2F8), Color(0xFFFBCFE8))), Offset(cx - u * 0.24f, cy - u * 0.10f), Size(u * 0.48f, u * 0.36f), CornerRadius(u * 0.08f))
            drawCircle(Color(0xFFEC4899), u * 0.10f, Offset(cx, cy + u * 0.08f))
            return true
        }

        // --- DAIRY, CHEESE & EGGS ---
        "egg_carton", "brown_egg_carton" -> {
            drawGroundShadow()
            val eggC = if (artKey == "brown_egg_carton") Color(0xFFD97706) else Color(0xFFFFFFFF)
            drawRoundRect(Color(0xFFD6CFC4), Offset(cx - u * 0.34f, cy - u * 0.02f), Size(u * 0.68f, u * 0.28f), CornerRadius(u * 0.08f))
            for (dx in listOf(-0.20f, 0f, 0.20f)) {
                drawOval(eggC, Offset(cx + u * dx - u * 0.085f, cy - u * 0.20f), Size(u * 0.17f, u * 0.24f))
                drawOval(Color(0x22000000), Offset(cx + u * dx - u * 0.085f, cy - u * 0.20f), Size(u * 0.17f, u * 0.24f), style = Stroke(u * 0.015f))
            }
            return true
        }

        "milk_bottle", "laban_bottle" -> {
            drawGroundShadow()
            val isLaban = artKey == "laban_bottle"
            val capC = if (isLaban) Color(0xFF16A34A) else Color(0xFF1D4ED8)
            val labelC = if (isLaban) Color(0xFF15803D) else Color(0xFF2563EB)
            // Cap + neck
            drawRoundRect(capC, Offset(cx - u * 0.09f, cy - u * 0.36f), Size(u * 0.18f, u * 0.09f), CornerRadius(u * 0.03f))
            // White dairy jug body
            drawRoundRect(Brush.horizontalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE2E8F0))), Offset(cx - u * 0.22f, cy - u * 0.26f), Size(u * 0.44f, u * 0.56f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.22f, cy - u * 0.26f), Size(u * 0.44f, u * 0.56f), CornerRadius(u * 0.12f), style = Stroke(u * 0.02f))
            // Blue/green dairy label band
            drawRoundRect(labelC, Offset(cx - u * 0.21f, cy - u * 0.04f), Size(u * 0.42f, u * 0.20f), CornerRadius(u * 0.03f))
            drawCircle(Color.White.copy(alpha = 0.85f), u * 0.05f, Offset(cx, cy + u * 0.06f))
            return true
        }

        "luna_milk_can", "evaporated_milk_can", "condensed_milk_can" -> {
            drawGroundShadow()
            val (topBand, botBand) = when (artKey) {
                "luna_milk_can" -> Color(0xFFDC2626) to Color(0xFFFEF3C7)
                "condensed_milk_can" -> Color(0xFF1D4ED8) to Color(0xFFFEF9C3)
                else -> Color(0xFF0284C7) to Color(0xFFF8FAFC)
            }
            drawMetalCan(topBand, botBand, Color(0xFFF59E0B), isShort = false)
            return true
        }

        "milk_powder_tin", "ghee_tin", "oats_tin", "cocoa_tin", "baking_powder_tin" -> {
            drawGroundShadow()
            val (c1, c2, lidC) = when (artKey) {
                "milk_powder_tin" -> Triple(Color(0xFFFACC15), Color(0xFFCA8A04), Color(0xFF1D4ED8))
                "ghee_tin" -> Triple(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFF15803D))
                "oats_tin" -> Triple(Color(0xFFDC2626), Color(0xFF991B1B), Color(0xFFF8FAFC))
                "cocoa_tin" -> Triple(Color(0xFF78350F), Color(0xFF451A03), Color(0xFFF59E0B))
                else -> Triple(Color(0xFFEA580C), Color(0xFFC2410C), Color(0xFFFACC15))
            }
            drawRoundRect(lidC, Offset(cx - u * 0.24f, cy - u * 0.34f), Size(u * 0.48f, u * 0.10f), CornerRadius(u * 0.04f))
            drawRoundRect(Brush.horizontalGradient(listOf(c1, c2)), Offset(cx - u * 0.22f, cy - u * 0.24f), Size(u * 0.44f, u * 0.54f), CornerRadius(u * 0.06f))
            drawRoundRect(Color.White.copy(alpha = 0.88f), Offset(cx - u * 0.16f, cy - u * 0.08f), Size(u * 0.32f, u * 0.20f), CornerRadius(u * 0.05f))
            return true
        }

        "qishta_can" -> {
            drawGroundShadow()
            drawMetalCan(Color(0xFFFEF3C7), Color(0xFF1D4ED8), Color(0xFFF59E0B), isShort = true)
            return true
        }

        "yogurt_cup", "labneh_tub" -> {
            drawGroundShadow()
            val lidColor = if (artKey == "labneh_tub") Color(0xFF0EA5E9) else Color(0xFF2563EB)
            drawRoundRect(lidColor, Offset(cx - u * 0.27f, cy - u * 0.22f), Size(u * 0.54f, u * 0.10f), CornerRadius(u * 0.05f))
            drawRoundRect(Color(0xFFFFFFFF), Offset(cx - u * 0.22f, cy - u * 0.12f), Size(u * 0.44f, u * 0.38f), CornerRadius(u * 0.08f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.22f, cy - u * 0.12f), Size(u * 0.44f, u * 0.38f), CornerRadius(u * 0.08f), style = Stroke(u * 0.02f))
            drawRoundRect(lidColor.copy(alpha = 0.18f), Offset(cx - u * 0.17f, cy + u * 0.02f), Size(u * 0.34f, u * 0.14f), CornerRadius(u * 0.04f))
            return true
        }

        "triangle_cheese_box" -> {
            drawGroundShadow()
            // Iconic round flat red-and-white triangle cheese box
            drawCircle(Color(0xFFDC2626), u * 0.28f, Offset(cx - u * 0.04f, cy + u * 0.02f))
            drawCircle(Color(0xFFFFFFFF), u * 0.23f, Offset(cx - u * 0.04f, cy + u * 0.02f))
            // Visible foil triangle wedge
            val wedge = Path().apply {
                moveTo(cx + u * 0.02f, cy - u * 0.02f)
                lineTo(cx + u * 0.30f, cy + u * 0.12f)
                lineTo(cx + u * 0.06f, cy + u * 0.24f)
                close()
            }
            drawPath(wedge, Color(0xFFFDE68A))
            drawPath(wedge, Color(0xFFD97706), style = Stroke(u * 0.02f))
            return true
        }

        "square_cheese_box", "white_cheese_pack", "feta_cheese_pack", "halloumi_pack", "sliced_cheese_pack" -> {
            drawGroundShadow()
            val (c1, c2) = when (artKey) {
                "sliced_cheese_pack" -> Color(0xFFF59E0B) to Color(0xFFFEF3C7)
                "halloumi_pack" -> Color(0xFF16A34A) to Color(0xFFDCFCE7)
                else -> Color(0xFF2563EB) to Color(0xFFEFF6FF)
            }
            drawRoundRect(c1, Offset(cx - u * 0.28f, cy - u * 0.22f), Size(u * 0.56f, u * 0.46f), CornerRadius(u * 0.08f))
            drawRoundRect(c2, Offset(cx - u * 0.21f, cy - u * 0.12f), Size(u * 0.42f, u * 0.28f), CornerRadius(u * 0.05f))
            return true
        }

        "mozzarella_bag" -> {
            drawGroundShadow()
            drawSupermarketPouch(Color(0xFF1D4ED8), Color(0xFF1E3A8A), Color(0xFFFEF9C3))
            return true
        }

        "liquid_cheese_jar", "mayo_jar", "tahini_jar", "honey_jar", "jam_jar", "peanut_butter_jar", "nutella_jar" -> {
            drawGroundShadow()
            val (fillC, lidC, labelC) = when (artKey) {
                "liquid_cheese_jar" -> Triple(Color(0xFFFFFBEB), Color(0xFF2563EB), Color(0xFF3B82F6))
                "mayo_jar" -> Triple(Color(0xFFFEFCE8), Color(0xFF1D4ED8), Color(0xFFEF4444))
                "tahini_jar" -> Triple(Color(0xFFD6B98C), Color(0xFF15803D), Color(0xFF16A34A))
                "honey_jar" -> Triple(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFFFEF3C7))
                "jam_jar" -> Triple(Color(0xFFDC2626), Color(0xFF991B1B), Color(0xFFFEE2E2))
                "peanut_butter_jar" -> Triple(Color(0xFFC27834), Color(0xFFDC2626), Color(0xFFFEF3C7))
                else -> Triple(Color(0xFF451A03), Color(0xFFFFFFFF), Color(0xFFEF4444))
            }
            drawGlassJar(fillC, lidC, labelC)
            return true
        }

        "cheddar_tin" -> {
            drawGroundShadow()
            drawMetalCan(Color(0xFF1D4ED8), Color(0xFFFACC15), Color(0xFF2563EB), isShort = true)
            return true
        }

        "butter_block" -> {
            drawGroundShadow()
            drawRoundRect(Brush.linearGradient(listOf(Color(0xFFFEF08A), Color(0xFFEAB308))), Offset(cx - u * 0.30f, cy - u * 0.14f), Size(u * 0.60f, u * 0.30f), CornerRadius(u * 0.06f))
            drawRoundRect(Color(0xFF1D4ED8), Offset(cx - u * 0.14f, cy - u * 0.08f), Size(u * 0.28f, u * 0.14f), CornerRadius(u * 0.04f))
            return true
        }

        "choco_milk_pack", "cooking_cream_carton", "whipping_cream_carton", "juice_carton" -> {
            drawGroundShadow()
            val (c1, c2, badgeC) = when (artKey) {
                "choco_milk_pack" -> Triple(Color(0xFF78350F), Color(0xFF451A03), Color(0xFFFDE68A))
                "juice_carton" -> Triple(Color(0xFFFB923C), Color(0xFFEA580C), Color(0xFFFEF08A))
                "whipping_cream_carton" -> Triple(Color(0xFFEC4899), Color(0xFFBE185D), Color(0xFFFFFFFF))
                else -> Triple(Color(0xFF2563EB), Color(0xFF1D4ED8), Color(0xFFFFFFFF))
            }
            drawRoundRect(Brush.verticalGradient(listOf(c1, c2)), Offset(cx - u * 0.20f, cy - u * 0.28f), Size(u * 0.40f, u * 0.58f), CornerRadius(u * 0.06f))
            drawCircle(badgeC, u * 0.10f, Offset(cx, cy + u * 0.02f))
            drawRoundRect(Color.White, Offset(cx - u * 0.06f, cy - u * 0.34f), Size(u * 0.12f, u * 0.07f), CornerRadius(u * 0.02f))
            return true
        }

        // --- PANTRY, RICE, OILS, PASTA ---
        "rice_bag_green", "rice_bag_red", "rice_bag_gold", "rice_bag_blue",
        "sugar_bag", "white_flour_bag", "brown_flour_bag", "semolina_bag",
        "red_lentils_bag", "bulgur_bag", "split_fava_bag" -> {
            drawGroundShadow()
            val (bagC, stripeC, emblemC) = when (artKey) {
                "rice_bag_green" -> Triple(Color(0xFFFEFCE8), Color(0xFF15803D), Color(0xFFEAB308))
                "rice_bag_red" -> Triple(Color(0xFFFEFCE8), Color(0xFFDC2626), Color(0xFFF59E0B))
                "rice_bag_gold" -> Triple(Color(0xFFFEF3C7), Color(0xFFB45309), Color(0xFFF59E0B))
                "rice_bag_blue" -> Triple(Color(0xFFEFF6FF), Color(0xFF1D4ED8), Color(0xFF3B82F6))
                "sugar_bag" -> Triple(Color(0xFFFFFFFF), Color(0xFF2563EB), Color(0xFF60A5FA))
                "brown_flour_bag" -> Triple(Color(0xFFE7D3B7), Color(0xFF92400E), Color(0xFFD97706))
                "red_lentils_bag" -> Triple(Color(0xFFFFEDD5), Color(0xFFEA580C), Color(0xFFFB923C))
                else -> Triple(Color(0xFFFAF5EC), Color(0xFFD97706), Color(0xFFF59E0B))
            }
            // Supermarket grain/flour sack
            drawRoundRect(bagC, Offset(cx - u * 0.25f, cy - u * 0.28f), Size(u * 0.50f, u * 0.58f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0x22000000), Offset(cx - u * 0.25f, cy - u * 0.28f), Size(u * 0.50f, u * 0.58f), CornerRadius(u * 0.10f), style = Stroke(u * 0.02f))
            drawRoundRect(stripeC, Offset(cx - u * 0.24f, cy - u * 0.28f), Size(u * 0.48f, u * 0.11f), CornerRadius(u * 0.05f))
            drawCircle(emblemC, u * 0.11f, Offset(cx, cy + u * 0.04f))
            return true
        }

        "cooking_oil_jug" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.08f, cy - u * 0.36f), Size(u * 0.16f, u * 0.08f), CornerRadius(u * 0.03f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308))), Offset(cx - u * 0.22f, cy - u * 0.26f), Size(u * 0.44f, u * 0.56f), CornerRadius(u * 0.12f))
            // Jug handle cut
            drawRoundRect(Color.White, Offset(cx + u * 0.06f, cy - u * 0.18f), Size(u * 0.10f, u * 0.16f), CornerRadius(u * 0.05f))
            drawRoundRect(Color(0xFF15803D), Offset(cx - u * 0.18f, cy + u * 0.02f), Size(u * 0.34f, u * 0.16f), CornerRadius(u * 0.04f))
            return true
        }

        "olive_oil_bottle", "vinegar_bottle", "apple_vinegar_bottle", "soy_sauce_bottle",
        "pomegranate_molasses", "rose_water_bottle", "hot_sauce_bottle", "ketchup_bottle", "vanilla_bottle" -> {
            drawGroundShadow()
            val (bodyC, capC, labelC) = when (artKey) {
                "olive_oil_bottle" -> Triple(Color(0xFF3F6212), Color(0xFFEAB308), Color(0xFFFEF08A))
                "ketchup_bottle" -> Triple(Color(0xFFDC2626), Color(0xFFFFFFFF), Color(0xFFFEF2F2))
                "hot_sauce_bottle" -> Triple(Color(0xFFEA580C), Color(0xFFDC2626), Color(0xFFFEF08A))
                "rose_water_bottle" -> Triple(Color(0xFFE0F2FE), Color(0xFFEC4899), Color(0xFFFBCFE8))
                "soy_sauce_bottle", "pomegranate_molasses" -> Triple(Color(0xFF291306), Color(0xFFDC2626), Color(0xFFF59E0B))
                "apple_vinegar_bottle" -> Triple(Color(0xFFD97706), Color(0xFF16A34A), Color(0xFFFEF3C7))
                "vanilla_bottle" -> Triple(Color(0xFF78350F), Color(0xFF111827), Color(0xFFFEF3C7))
                else -> Triple(Color(0xFFE2E8F0), Color(0xFF2563EB), Color(0xFFDBEAFE))
            }
            // Bottle neck & cap
            drawRoundRect(capC, Offset(cx - u * 0.06f, cy - u * 0.38f), Size(u * 0.12f, u * 0.08f), CornerRadius(u * 0.03f))
            drawRoundRect(bodyC, Offset(cx - u * 0.055f, cy - u * 0.30f), Size(u * 0.11f, u * 0.14f), CornerRadius(u * 0.02f))
            // Body
            drawRoundRect(bodyC, Offset(cx - u * 0.16f, cy - u * 0.18f), Size(u * 0.32f, u * 0.48f), CornerRadius(u * 0.10f))
            drawRoundRect(labelC, Offset(cx - u * 0.14f, cy - u * 0.04f), Size(u * 0.28f, u * 0.18f), CornerRadius(u * 0.04f))
            return true
        }

        "salt_canister" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFF1D4ED8), Offset(cx - u * 0.16f, cy - u * 0.30f), Size(u * 0.32f, u * 0.60f), CornerRadius(u * 0.07f))
            drawRoundRect(Color.White, Offset(cx - u * 0.16f, cy - u * 0.32f), Size(u * 0.32f, u * 0.08f), CornerRadius(u * 0.04f))
            drawCircle(Color.White, u * 0.09f, Offset(cx, cy + u * 0.02f))
            return true
        }

        "pasta_bag", "vermicelli_pack", "pakistani_vermicelli" -> {
            drawGroundShadow()
            val (c1, c2) = if (artKey == "pasta_bag") Color(0xFF2563EB) to Color(0xFFFACC15) else Color(0xFFEA580C) to Color(0xFFFDE047)
            drawSupermarketPouch(c1, c1.copy(alpha = 0.85f), c2)
            for (dy in listOf(-0.02f, 0.05f, 0.12f)) {
                drawLine(Color(0xFFB45309), Offset(cx - u * 0.12f, cy + u * dy), Offset(cx + u * 0.12f, cy + u * dy), u * 0.025f, StrokeCap.Round)
            }
            return true
        }

        "indomie_pack" -> {
            drawGroundShadow()
            drawRoundRect(Brush.linearGradient(listOf(Color(0xFFDC2626), Color(0xFFFACC15))), Offset(cx - u * 0.32f, cy - u * 0.22f), Size(u * 0.64f, u * 0.44f), CornerRadius(u * 0.08f))
            drawCircle(Color(0xFFFFFFFF), u * 0.14f, Offset(cx, cy + u * 0.02f))
            drawCircle(Color(0xFFF59E0B), u * 0.10f, Offset(cx, cy + u * 0.02f))
            return true
        }

        "yeast_pack", "cornstarch_box", "baking_soda_box", "creme_caramel_box", "jelly_box",
        "dream_whip_box", "cereal_box", "bouillon_box", "red_tea_box", "green_tea_box", "cappuccino_box" -> {
            drawGroundShadow()
            val (bg1, bg2, accent) = when (artKey) {
                "red_tea_box" -> Triple(Color(0xFFFACC15), Color(0xFFEAB308), Color(0xFFDC2626))
                "green_tea_box" -> Triple(Color(0xFF16A34A), Color(0xFF15803D), Color(0xFFFEF08A))
                "bouillon_box" -> Triple(Color(0xFFFACC15), Color(0xFFD97706), Color(0xFFDC2626))
                "jelly_box" -> Triple(Color(0xFFE11D48), Color(0xFFBE123C), Color(0xFFFECDD3))
                "creme_caramel_box" -> Triple(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFFFEF3C7))
                "dream_whip_box" -> Triple(Color(0xFF2563EB), Color(0xFF1D4ED8), Color(0xFFFFFFFF))
                "baking_soda_box" -> Triple(Color(0xFFF97316), Color(0xFFEA580C), Color(0xFFFEF08A))
                "cornstarch_box" -> Triple(Color(0xFFEAB308), Color(0xFFCA8A04), Color(0xFF1D4ED8))
                "cappuccino_box" -> Triple(Color(0xFF78350F), Color(0xFF451A03), Color(0xFFFDE68A))
                "cereal_box" -> Triple(Color(0xFF16A34A), Color(0xFF15803D), Color(0xFFFACC15))
                else -> Triple(Color(0xFFDC2626), Color(0xFF991B1B), Color(0xFFFDE68A))
            }
            drawRoundRect(Brush.verticalGradient(listOf(bg1, bg2)), Offset(cx - u * 0.26f, cy - u * 0.26f), Size(u * 0.52f, u * 0.54f), CornerRadius(u * 0.08f))
            drawRoundRect(accent, Offset(cx - u * 0.19f, cy - u * 0.10f), Size(u * 0.38f, u * 0.22f), CornerRadius(u * 0.06f))
            return true
        }

        // --- CANNED GOODS ---
        "tuna_can", "sardines_can" -> {
            drawGroundShadow()
            drawMetalCan(Color(0xFF0284C7), Color(0xFFE0F2FE), Color(0xFF1D4ED8), isShort = true)
            return true
        }

        "tomato_paste_can", "red_beans_can", "white_beans_can", "peas_can", "ful_can",
        "chickpeas_can", "corn_can", "mushroom_can" -> {
            drawGroundShadow()
            val (c1, badge) = when (artKey) {
                "tomato_paste_can" -> Color(0xFFDC2626) to Color(0xFFFEF2F2)
                "red_beans_can" -> Color(0xFF991B1B) to Color(0xFFFECACA)
                "white_beans_can" -> Color(0xFF0284C7) to Color(0xFFFFFFFF)
                "peas_can" -> Color(0xFF16A34A) to Color(0xFFDCFCE7)
                "corn_can" -> Color(0xFFEAB308) to Color(0xFFFEF9C3)
                "ful_can" -> Color(0xFF92400E) to Color(0xFFFEF3C7)
                "chickpeas_can" -> Color(0xFFD97706) to Color(0xFFFEF3C7)
                else -> Color(0xFF57534E) to Color(0xFFF5F5F4)
            }
            drawMetalCan(c1, Color(0xFFFFFFFF), badge, isShort = false)
            return true
        }

        "green_olives_jar", "black_olives_jar", "pickles_jar", "grape_leaves_jar" -> {
            drawGroundShadow()
            val fillC = when (artKey) {
                "black_olives_jar" -> Color(0xFF1F2937)
                "pickles_jar" -> Color(0xFF65A30D)
                "grape_leaves_jar" -> Color(0xFF15803D)
                else -> Color(0xFF84CC16)
            }
            drawGlassJar(fillC, Color(0xFF166534), Color(0xFFFEF3C7))
            return true
        }

        // --- COFFEE, DRINKS & SPICES ---
        "nescafe_jar" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.16f, cy - u * 0.34f), Size(u * 0.32f, u * 0.10f), CornerRadius(u * 0.04f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF5C2D12), Color(0xFF291306))), Offset(cx - u * 0.21f, cy - u * 0.24f), Size(u * 0.42f, u * 0.54f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.18f, cy - u * 0.06f), Size(u * 0.36f, u * 0.18f), CornerRadius(u * 0.04f))
            return true
        }

        "arabic_coffee_bag", "turkish_coffee_pack" -> {
            drawGroundShadow()
            val (c1, c2) = if (artKey == "arabic_coffee_bag") Color(0xFF065F46) to Color(0xFFF59E0B) else Color(0xFF78350F) to Color(0xFFFDE68A)
            drawSupermarketPouch(c1, c1.copy(alpha = 0.85f), c2)
            return true
        }

        "water_pack" -> {
            drawGroundShadow()
            for (dx in listOf(-0.16f, 0f, 0.16f)) {
                drawRoundRect(Color(0xFF0284C7), Offset(cx + u * dx - u * 0.04f, cy - u * 0.32f), Size(u * 0.08f, u * 0.06f), CornerRadius(u * 0.02f))
                drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFE0F2FE), Color(0xFF7DD3FC))), Offset(cx + u * dx - u * 0.07f, cy - u * 0.26f), Size(u * 0.14f, u * 0.54f), CornerRadius(u * 0.05f))
                drawRoundRect(Color(0xFF0284C7), Offset(cx + u * dx - u * 0.07f, cy - u * 0.04f), Size(u * 0.14f, u * 0.12f), CornerRadius(u * 0.02f))
            }
            return true
        }

        "soda_can" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.16f, cy - u * 0.30f), Size(u * 0.32f, u * 0.06f), CornerRadius(u * 0.03f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF1D4ED8), Color(0xFF1E3A8A))), Offset(cx - u * 0.18f, cy - u * 0.26f), Size(u * 0.36f, u * 0.56f), CornerRadius(u * 0.08f))
            drawCircle(Color(0xFFEF4444), u * 0.09f, Offset(cx, cy + u * 0.02f))
            return true
        }

        "spice_mandi", "spice_kabsa", "spice_garlic", "spice_onion", "spice_red_chili",
        "spice_chili_powder", "spice_cumin", "spice_black_pepper", "spice_cardamom",
        "spice_cloves", "spice_cinnamon", "spice_turmeric", "spice_nigella",
        "spice_bay_leaf", "spice_mixed", "spice_paprika", "spice_coriander",
        "spice_zaatar", "spice_sumac" -> {
            drawGroundShadow()
            val spiceColor = when (artKey) {
                "spice_turmeric" -> Color(0xFFEAB308)
                "spice_red_chili", "spice_chili_powder", "spice_paprika" -> Color(0xFFDC2626)
                "spice_sumac" -> Color(0xFF9F1239)
                "spice_black_pepper", "spice_nigella" -> Color(0xFF1F2937)
                "spice_cardamom", "spice_bay_leaf", "spice_zaatar" -> Color(0xFF4D7C0F)
                "spice_garlic", "spice_onion" -> Color(0xFFFEF3C7)
                "spice_cinnamon", "spice_cloves" -> Color(0xFF78350F)
                else -> Color(0xFFB45309)
            }
            // Glass spice jar with brushed metallic cap
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.14f, cy - u * 0.32f), Size(u * 0.28f, u * 0.09f), CornerRadius(u * 0.04f))
            drawRoundRect(Color(0xFFF8FAFC), Offset(cx - u * 0.20f, cy - u * 0.23f), Size(u * 0.40f, u * 0.52f), CornerRadius(u * 0.10f))
            drawRoundRect(spiceColor, Offset(cx - u * 0.17f, cy - u * 0.14f), Size(u * 0.34f, u * 0.40f), CornerRadius(u * 0.08f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.20f, cy - u * 0.23f), Size(u * 0.40f, u * 0.52f), CornerRadius(u * 0.10f), style = Stroke(u * 0.02f))
            drawRoundRect(Color.White.copy(alpha = 0.88f), Offset(cx - u * 0.14f, cy - u * 0.02f), Size(u * 0.28f, u * 0.14f), CornerRadius(u * 0.04f))
            return true
        }

        // --- BAKERY & SNACKS ---
        "pita_white", "pita_brown", "tamees_bread", "tortilla_pack" -> {
            drawGroundShadow()
            val breadC = if (artKey == "pita_brown") Color(0xFFB45309) else Color(0xFFFDE68A)
            drawCircle(breadC, u * 0.26f, Offset(cx - u * 0.04f, cy + u * 0.04f))
            drawCircle(breadC.copy(alpha = 0.9f), u * 0.24f, Offset(cx + u * 0.06f, cy - u * 0.02f))
            drawCircle(Color(0x2892400E), u * 0.24f, Offset(cx + u * 0.06f, cy - u * 0.02f), style = Stroke(u * 0.02f))
            return true
        }

        "toast_loaf", "samoli_roll", "burger_buns", "rusk_pack", "breadcrumbs_pack" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFD97706), Offset(cx - u * 0.28f, cy - u * 0.20f), Size(u * 0.56f, u * 0.44f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFFFEF3C7), Offset(cx - u * 0.22f, cy - u * 0.12f), Size(u * 0.44f, u * 0.30f), CornerRadius(u * 0.08f))
            return true
        }

        "croissant", "fatayer_pack", "donut", "cake_slice", "maamoul_box", "cookies_pack",
        "biscuit_pack", "tea_biscuits_pack", "wafer_pack" -> {
            drawGroundShadow()
            if (artKey == "donut") {
                drawCircle(Color(0xFFEC4899), u * 0.24f, Offset(cx, cy + u * 0.02f))
                drawCircle(Color(0xFFFFFFFF), u * 0.09f, Offset(cx, cy + u * 0.02f))
            } else {
                drawRoundRect(Brush.linearGradient(listOf(Color(0xFFF59E0B), Color(0xFFB45309))), Offset(cx - u * 0.28f, cy - u * 0.18f), Size(u * 0.56f, u * 0.38f), CornerRadius(u * 0.14f))
                drawCircle(Color(0xFFFEF3C7), u * 0.08f, Offset(cx - u * 0.10f, cy))
                drawCircle(Color(0xFFFEF3C7), u * 0.08f, Offset(cx + u * 0.10f, cy))
            }
            return true
        }

        "chips_bag", "popcorn_bag", "sunflower_seeds_bag", "mixed_nuts_pack", "pistachio_pack",
        "cashew_pack", "almond_pack", "walnut_pack", "peanuts_pack", "raisins_pack" -> {
            drawGroundShadow()
            val (c1, c2, badge) = when (artKey) {
                "chips_bag" -> Triple(Color(0xFFFACC15), Color(0xFFEAB308), Color(0xFFDC2626))
                "popcorn_bag" -> Triple(Color(0xFFDC2626), Color(0xFF991B1B), Color(0xFFFEF9C3))
                "sunflower_seeds_bag" -> Triple(Color(0xFF15803D), Color(0xFF14532D), Color(0xFFFACC15))
                "raisins_pack" -> Triple(Color(0xFF7E22CE), Color(0xFF581C87), Color(0xFFF3E8FF))
                else -> Triple(Color(0xFFB45309), Color(0xFF78350F), Color(0xFFFEF3C7))
            }
            drawSupermarketPouch(c1, c2, badge)
            return true
        }

        "chocolate_bar", "gum_pack", "halawa_tub" -> {
            drawGroundShadow()
            val c1 = when (artKey) {
                "gum_pack" -> Color(0xFF0EA5E9)
                "halawa_tub" -> Color(0xFFD97706)
                else -> Color(0xFF5C2D12)
            }
            drawRoundRect(c1, Offset(cx - u * 0.30f, cy - u * 0.16f), Size(u * 0.60f, u * 0.34f), CornerRadius(u * 0.07f))
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.18f, cy - u * 0.08f), Size(u * 0.36f, u * 0.16f), CornerRadius(u * 0.04f))
            return true
        }
    }
    return false
}

private fun DrawScope.drawSupermarketPouch(topColor: Color, botColor: Color, windowColor: Color) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val u = minOf(size.width, size.height)
    drawRoundRect(Brush.verticalGradient(listOf(topColor, botColor)), Offset(cx - u * 0.25f, cy - u * 0.30f), Size(u * 0.50f, u * 0.60f), CornerRadius(u * 0.09f))
    // Top crimp seal
    drawLine(Color.White.copy(alpha = 0.45f), Offset(cx - u * 0.22f, cy - u * 0.24f), Offset(cx + u * 0.22f, cy - u * 0.24f), u * 0.025f, StrokeCap.Round)
    // Center product emblem
    drawRoundRect(windowColor, Offset(cx - u * 0.17f, cy - u * 0.12f), Size(u * 0.34f, u * 0.28f), CornerRadius(u * 0.07f))
}

private fun DrawScope.drawMetalCan(topBand: Color, botBand: Color, emblemC: Color, isShort: Boolean) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val u = minOf(size.width, size.height)
    val canW = if (isShort) u * 0.54f else u * 0.42f
    val canH = if (isShort) u * 0.36f else u * 0.54f
    val left = cx - canW / 2f
    val top = cy - canH / 2f

    // Metallic body
    drawRoundRect(botBand, Offset(left, top), Size(canW, canH), CornerRadius(u * 0.06f))
    drawRoundRect(topBand, Offset(left, top), Size(canW, canH * 0.52f), CornerRadius(u * 0.06f))
    // Metallic rim top & bottom
    drawRoundRect(Color(0xFFCBD5E1), Offset(left - u * 0.015f, top - u * 0.02f), Size(canW + u * 0.03f, u * 0.06f), CornerRadius(u * 0.03f))
    drawRoundRect(Color(0xFF94A3B8), Offset(left - u * 0.015f, top + canH - u * 0.04f), Size(canW + u * 0.03f, u * 0.055f), CornerRadius(u * 0.03f))
    // Center emblem
    drawCircle(emblemC, minOf(canW, canH) * 0.24f, Offset(cx, cy + canH * 0.04f))
}

private fun DrawScope.drawGlassJar(fillColor: Color, lidColor: Color, labelColor: Color) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val u = minOf(size.width, size.height)
    drawRoundRect(lidColor, Offset(cx - u * 0.17f, cy - u * 0.34f), Size(u * 0.34f, u * 0.10f), CornerRadius(u * 0.04f))
    drawRoundRect(fillColor, Offset(cx - u * 0.22f, cy - u * 0.24f), Size(u * 0.44f, u * 0.54f), CornerRadius(u * 0.11f))
    drawRoundRect(Color(0x26000000), Offset(cx - u * 0.22f, cy - u * 0.24f), Size(u * 0.44f, u * 0.54f), CornerRadius(u * 0.11f), style = Stroke(u * 0.02f))
    drawRoundRect(labelColor, Offset(cx - u * 0.18f, cy - u * 0.05f), Size(u * 0.36f, u * 0.18f), CornerRadius(u * 0.04f))
    drawLine(Color.White.copy(alpha = 0.5f), Offset(cx - u * 0.14f, cy - u * 0.18f), Offset(cx - u * 0.14f, cy + u * 0.20f), u * 0.03f, StrokeCap.Round)
}
