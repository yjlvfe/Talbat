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
import androidx.compose.ui.graphics.drawscope.rotate

internal fun DrawScope.drawHouseholdCareArt(artKey: String): Boolean {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val u = minOf(w, h)

    when (artKey) {
        // --- CLEANING & HOUSEHOLD ---
        "dish_soap_bottle" -> {
            drawGroundShadow()
            // Classic curved green dishwashing liquid bottle
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.06f, cy - u * 0.36f), Size(u * 0.12f, u * 0.08f), CornerRadius(u * 0.03f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF22C55E), Color(0xFF15803D))), Offset(cx - u * 0.19f, cy - u * 0.26f), Size(u * 0.38f, u * 0.56f), CornerRadius(u * 0.14f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.14f, cy - u * 0.06f), Size(u * 0.28f, u * 0.20f), CornerRadius(u * 0.06f))
            // Bubbles
            drawCircle(Color(0xFFBAE6FD), u * 0.055f, Offset(cx + u * 0.22f, cy - u * 0.18f))
            drawCircle(Color(0xFF7DD3FC), u * 0.035f, Offset(cx + u * 0.26f, cy - u * 0.06f))
            return true
        }

        "laundry_detergent_box" -> {
            drawGroundShadow()
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFF97316), Color(0xFFEA580C))), Offset(cx - u * 0.26f, cy - u * 0.28f), Size(u * 0.52f, u * 0.58f), CornerRadius(u * 0.08f))
            drawCircle(Color(0xFF1D4ED8), u * 0.15f, Offset(cx, cy + u * 0.02f))
            drawCircle(Color(0xFFFEF08A), u * 0.09f, Offset(cx, cy + u * 0.02f))
            return true
        }

        "clorox_white_jug", "clorox_color_jug", "fabric_softener_jug" -> {
            drawGroundShadow()
            val (bodyC, capC, labelC) = when (artKey) {
                "clorox_color_jug" -> Triple(Color(0xFFDB2777), Color(0xFF831843), Color(0xFFFCE7F3))
                "fabric_softener_jug" -> Triple(Color(0xFF38BDF8), Color(0xFF0284C7), Color(0xFFE0F2FE))
                else -> Triple(Color(0xFFF8FAFC), Color(0xFF1D4ED8), Color(0xFF2563EB))
            }
            // Jug cap
            drawRoundRect(capC, Offset(cx - u * 0.14f, cy - u * 0.36f), Size(u * 0.14f, u * 0.08f), CornerRadius(u * 0.03f))
            // Jug body with handle
            drawRoundRect(bodyC, Offset(cx - u * 0.24f, cy - u * 0.26f), Size(u * 0.48f, u * 0.56f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.24f, cy - u * 0.26f), Size(u * 0.48f, u * 0.56f), CornerRadius(u * 0.12f), style = Stroke(u * 0.02f))
            // Handle cutout
            drawRoundRect(Color(0xFFFFFFFF), Offset(cx + u * 0.08f, cy - u * 0.18f), Size(u * 0.10f, u * 0.18f), CornerRadius(u * 0.05f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx + u * 0.08f, cy - u * 0.18f), Size(u * 0.10f, u * 0.18f), CornerRadius(u * 0.05f), style = Stroke(u * 0.02f))
            // Diamond Clorox-style label
            drawRoundRect(labelC, Offset(cx - u * 0.19f, cy + u * 0.02f), Size(u * 0.26f, u * 0.18f), CornerRadius(u * 0.04f))
            return true
        }

        "dettol_bottle" -> {
            drawGroundShadow()
            // Iconic amber-brown Dettol bottle + emerald green cap & shield label
            drawRoundRect(Color(0xFF15803D), Offset(cx - u * 0.08f, cy - u * 0.36f), Size(u * 0.16f, u * 0.09f), CornerRadius(u * 0.03f))
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFD97706), Color(0xFF92400E))), Offset(cx - u * 0.21f, cy - u * 0.26f), Size(u * 0.42f, u * 0.56f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFFFFFFFF), Offset(cx - u * 0.16f, cy - u * 0.08f), Size(u * 0.32f, u * 0.24f), CornerRadius(u * 0.05f))
            drawCircle(Color(0xFF15803D), u * 0.07f, Offset(cx, cy + u * 0.04f))
            return true
        }

        "flash_cleaner_bottle" -> {
            drawGroundShadow()
            // Angled-neck toilet/bathroom cleaner bottle
            drawLine(Color(0xFFDC2626), Offset(cx - u * 0.02f, cy - u * 0.22f), Offset(cx + u * 0.12f, cy - u * 0.36f), u * 0.09f, StrokeCap.Round)
            drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF2563EB), Color(0xFF1E3A8A))), Offset(cx - u * 0.20f, cy - u * 0.22f), Size(u * 0.40f, u * 0.52f), CornerRadius(u * 0.12f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.15f, cy - u * 0.04f), Size(u * 0.30f, u * 0.20f), CornerRadius(u * 0.05f))
            return true
        }

        "glass_spray_bottle", "air_freshener_can" -> {
            drawGroundShadow()
            if (artKey == "glass_spray_bottle") {
                drawRoundRect(Color(0xFF1D4ED8), Offset(cx - u * 0.12f, cy - u * 0.34f), Size(u * 0.26f, u * 0.09f), CornerRadius(u * 0.04f))
                drawRoundRect(Brush.verticalGradient(listOf(Color(0xFF38BDF8), Color(0xFF0284C7))), Offset(cx - u * 0.18f, cy - u * 0.22f), Size(u * 0.36f, u * 0.52f), CornerRadius(u * 0.12f))
            } else {
                drawRoundRect(Color(0xFFFFFFFF), Offset(cx - u * 0.07f, cy - u * 0.36f), Size(u * 0.14f, u * 0.08f), CornerRadius(u * 0.03f))
                drawRoundRect(Brush.verticalGradient(listOf(Color(0xFFA855F7), Color(0xFF7E22CE))), Offset(cx - u * 0.14f, cy - u * 0.28f), Size(u * 0.28f, u * 0.58f), CornerRadius(u * 0.08f))
            }
            return true
        }

        "tissue_box" -> {
            drawGroundShadow()
            // White tissue pulled up out of sleek rectangular box
            val tissue = Path().apply {
                moveTo(cx - u * 0.14f, cy - u * 0.08f)
                quadraticTo(cx - u * 0.04f, cy - u * 0.34f, cx + u * 0.16f, cy - u * 0.24f)
                lineTo(cx + u * 0.10f, cy - u * 0.08f)
                close()
            }
            drawPath(tissue, Color(0xFFF8FAFC))
            drawPath(tissue, Color(0xFFCBD5E1), style = Stroke(u * 0.02f))
            drawRoundRect(Brush.linearGradient(listOf(Color(0xFF0EA5E9), Color(0xFF0284C7))), Offset(cx - u * 0.32f, cy - u * 0.08f), Size(u * 0.64f, u * 0.34f), CornerRadius(u * 0.08f))
            drawOval(Color(0xFF0369A1), Offset(cx - u * 0.14f, cy - u * 0.04f), Size(u * 0.28f, u * 0.06f))
            return true
        }

        "kitchen_towel_roll", "toilet_paper_pack", "table_cover_roll" -> {
            drawGroundShadow()
            val rollC = if (artKey == "table_cover_roll") Color(0xFFFEF3C7) else Color(0xFFFFFFFF)
            drawRoundRect(rollC, Offset(cx - u * 0.20f, cy - u * 0.26f), Size(u * 0.40f, u * 0.54f), CornerRadius(u * 0.08f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.20f, cy - u * 0.26f), Size(u * 0.40f, u * 0.54f), CornerRadius(u * 0.08f), style = Stroke(u * 0.02f))
            drawOval(Color(0xFFE2E8F0), Offset(cx - u * 0.20f, cy - u * 0.30f), Size(u * 0.40f, u * 0.12f))
            drawOval(Color(0xFF94A3B8), Offset(cx - u * 0.07f, cy - u * 0.27f), Size(u * 0.14f, u * 0.05f))
            return true
        }

        "zip_bags_small", "zip_bags_large", "foil_roll_box", "parchment_box", "cling_wrap_box" -> {
            drawGroundShadow()
            val (boxC, stripeC) = when (artKey) {
                "foil_roll_box" -> Color(0xFF94A3B8) to Color(0xFF1D4ED8)
                "parchment_box" -> Color(0xFFD97706) to Color(0xFFFEF3C7)
                "cling_wrap_box" -> Color(0xFF0EA5E9) to Color(0xFFE0F2FE)
                "zip_bags_large" -> Color(0xFF15803D) to Color(0xFFDCFCE7)
                else -> Color(0xFF2563EB) to Color(0xFFDBEAFE)
            }
            drawRoundRect(boxC, Offset(cx - u * 0.34f, cy - u * 0.14f), Size(u * 0.68f, u * 0.30f), CornerRadius(u * 0.06f))
            drawRoundRect(stripeC, Offset(cx - u * 0.28f, cy - u * 0.06f), Size(u * 0.56f, u * 0.12f), CornerRadius(u * 0.03f))
            return true
        }

        "plastic_bags_roll", "trash_bags_roll" -> {
            drawGroundShadow()
            val isTrash = artKey == "trash_bags_roll"
            val bagC = if (isTrash) Color(0xFF1F2937) else Color(0xFFE2E8F0)
            drawRoundRect(bagC, Offset(cx - u * 0.22f, cy - u * 0.24f), Size(u * 0.44f, u * 0.52f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0xFFEF4444), Offset(cx - u * 0.22f, cy - u * 0.04f), Size(u * 0.44f, u * 0.10f), CornerRadius(u * 0.02f))
            return true
        }

        "paper_cups_stack" -> {
            drawGroundShadow()
            for (dy in listOf(-0.14f, -0.06f, 0.02f)) {
                drawRoundRect(Color(0xFFFFFFFF), Offset(cx - u * 0.18f, cy + u * dy), Size(u * 0.36f, u * 0.26f), CornerRadius(u * 0.06f))
                drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.18f, cy + u * dy), Size(u * 0.36f, u * 0.26f), CornerRadius(u * 0.06f), style = Stroke(u * 0.02f))
            }
            return true
        }

        "charcoal_bag" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFF1F2937), Offset(cx - u * 0.24f, cy - u * 0.28f), Size(u * 0.48f, u * 0.58f), CornerRadius(u * 0.09f))
            // Flame icon
            drawCircle(Color(0xFFF97316), u * 0.11f, Offset(cx, cy + u * 0.05f))
            drawCircle(Color(0xFFFDE047), u * 0.06f, Offset(cx, cy + u * 0.07f))
            return true
        }

        "aaa_batteries" -> {
            drawGroundShadow()
            for (dx in listOf(-0.12f, 0.12f)) {
                drawRoundRect(Color(0xFF94A3B8), Offset(cx + u * dx - u * 0.04f, cy - u * 0.32f), Size(u * 0.08f, u * 0.06f), CornerRadius(u * 0.02f))
                drawRoundRect(Color(0xFF111827), Offset(cx + u * dx - u * 0.08f, cy - u * 0.26f), Size(u * 0.16f, u * 0.54f), CornerRadius(u * 0.04f))
                drawRoundRect(Color(0xFFD97706), Offset(cx + u * dx - u * 0.08f, cy - u * 0.26f), Size(u * 0.16f, u * 0.18f), CornerRadius(u * 0.04f))
            }
            return true
        }

        "dish_sponge" -> {
            drawGroundShadow()
            rotate(-12f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.28f, cy - u * 0.10f), Size(u * 0.56f, u * 0.26f), CornerRadius(u * 0.06f))
                drawRoundRect(Color(0xFF15803D), Offset(cx - u * 0.28f, cy - u * 0.16f), Size(u * 0.56f, u * 0.10f), CornerRadius(u * 0.04f))
            }
            return true
        }

        "rubber_gloves" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFFACC15), Offset(cx - u * 0.18f, cy - u * 0.12f), Size(u * 0.36f, u * 0.40f), CornerRadius(u * 0.10f))
            for (dx in listOf(-0.12f, -0.04f, 0.04f, 0.12f)) {
                drawRoundRect(Color(0xFFEAB308), Offset(cx + u * dx - u * 0.03f, cy - u * 0.28f), Size(u * 0.06f, u * 0.20f), CornerRadius(u * 0.03f))
            }
            return true
        }

        // --- PERSONAL CARE & PHARMACY ---
        "shampoo_bottle", "conditioner_bottle", "body_lotion_bottle", "coconut_oil_bottle",
        "hand_wash_pump", "deodorant_rollon" -> {
            drawGroundShadow()
            val (bodyC, capC, labelC) = when (artKey) {
                "shampoo_bottle" -> Triple(Color(0xFF0284C7), Color(0xFF1D4ED8), Color(0xFFFFFFFF))
                "conditioner_bottle" -> Triple(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFFFEF3C7))
                "coconut_oil_bottle" -> Triple(Color(0xFF0369A1), Color(0xFF075985), Color(0xFFBAE6FD))
                "hand_wash_pump" -> Triple(Color(0xFF10B981), Color(0xFFFFFFFF), Color(0xFFECFDF5))
                "deodorant_rollon" -> Triple(Color(0xFF1E3A8A), Color(0xFFE2E8F0), Color(0xFF60A5FA))
                else -> Triple(Color(0xFFFDE68A), Color(0xFFD97706), Color(0xFFFFFFFF))
            }
            drawRoundRect(capC, Offset(cx - u * 0.09f, cy - u * 0.36f), Size(u * 0.18f, u * 0.10f), CornerRadius(u * 0.04f))
            drawRoundRect(bodyC, Offset(cx - u * 0.18f, cy - u * 0.26f), Size(u * 0.36f, u * 0.56f), CornerRadius(u * 0.14f))
            drawRoundRect(labelC, Offset(cx - u * 0.13f, cy - u * 0.06f), Size(u * 0.26f, u * 0.20f), CornerRadius(u * 0.06f))
            return true
        }

        "body_soap_bar" -> {
            drawGroundShadow()
            drawRoundRect(Brush.linearGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE0F2FE))), Offset(cx - u * 0.30f, cy - u * 0.18f), Size(u * 0.60f, u * 0.36f), CornerRadius(u * 0.16f))
            drawRoundRect(Color(0xFFBAE6FD), Offset(cx - u * 0.30f, cy - u * 0.18f), Size(u * 0.60f, u * 0.36f), CornerRadius(u * 0.16f), style = Stroke(u * 0.025f))
            drawCircle(Color(0xFF7DD3FC), u * 0.055f, Offset(cx + u * 0.24f, cy - u * 0.20f))
            return true
        }

        "toothpaste_tube", "voltaren_tube", "face_wash_tube" -> {
            drawGroundShadow()
            val (bodyC, accentC) = when (artKey) {
                "voltaren_tube" -> Color(0xFFEA580C) to Color(0xFFFFFFFF)
                "face_wash_tube" -> Color(0xFF0EA5E9) to Color(0xFFE0F2FE)
                else -> Color(0xFFDC2626) to Color(0xFFFFFFFF)
            }
            rotate(-22f, Offset(cx, cy)) {
                drawRoundRect(bodyC, Offset(cx - u * 0.32f, cy - u * 0.11f), Size(u * 0.56f, u * 0.22f), CornerRadius(u * 0.05f))
                drawRoundRect(accentC, Offset(cx - u * 0.22f, cy - u * 0.06f), Size(u * 0.32f, u * 0.12f), CornerRadius(u * 0.03f))
                drawRoundRect(Color(0xFFF1F5F9), Offset(cx + u * 0.24f, cy - u * 0.06f), Size(u * 0.10f, u * 0.12f), CornerRadius(u * 0.02f))
            }
            return true
        }

        "toothbrush_pack" -> {
            drawGroundShadow()
            rotate(-35f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.36f, cy - u * 0.04f), Size(u * 0.68f, u * 0.08f), CornerRadius(u * 0.04f))
                drawRoundRect(Color(0xFFFFFFFF), Offset(cx + u * 0.16f, cy - u * 0.14f), Size(u * 0.16f, u * 0.12f), CornerRadius(u * 0.03f))
            }
            return true
        }

        "dental_floss", "cotton_buds_box" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFE0F2FE), Offset(cx - u * 0.20f, cy - u * 0.22f), Size(u * 0.40f, u * 0.46f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.20f, cy - u * 0.22f), Size(u * 0.40f, u * 0.14f), CornerRadius(u * 0.06f))
            return true
        }

        "vatika_jar", "vaseline_jar", "vicks_jar" -> {
            drawGroundShadow()
            val (lidC, jarC, badgeC) = when (artKey) {
                "vatika_jar" -> Triple(Color(0xFF15803D), Color(0xFF16A34A), Color(0xFFFEF08A))
                "vaseline_jar" -> Triple(Color(0xFF1D4ED8), Color(0xFFFEF3C7), Color(0xFF2563EB))
                else -> Triple(Color(0xFF15803D), Color(0xFF1D4ED8), Color(0xFFFFFFFF))
            }
            drawRoundRect(lidC, Offset(cx - u * 0.25f, cy - u * 0.24f), Size(u * 0.50f, u * 0.11f), CornerRadius(u * 0.05f))
            drawRoundRect(jarC, Offset(cx - u * 0.24f, cy - u * 0.14f), Size(u * 0.48f, u * 0.40f), CornerRadius(u * 0.10f))
            drawRoundRect(badgeC, Offset(cx - u * 0.16f, cy - u * 0.02f), Size(u * 0.32f, u * 0.16f), CornerRadius(u * 0.05f))
            return true
        }

        "disposable_razors" -> {
            drawGroundShadow()
            rotate(-25f, Offset(cx, cy)) {
                drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.04f, cy - u * 0.16f), Size(u * 0.08f, u * 0.46f), CornerRadius(u * 0.04f))
                drawRoundRect(Color(0xFF334155), Offset(cx - u * 0.18f, cy - u * 0.24f), Size(u * 0.36f, u * 0.10f), CornerRadius(u * 0.03f))
            }
            return true
        }

        "hair_ties" -> {
            drawGroundShadow()
            drawCircle(Color(0xFFEC4899), u * 0.16f, Offset(cx - u * 0.10f, cy), style = Stroke(u * 0.07f))
            drawCircle(Color(0xFF8B5CF6), u * 0.16f, Offset(cx + u * 0.10f, cy + u * 0.04f), style = Stroke(u * 0.07f))
            return true
        }

        "diapers_pack", "baby_wipes_pack", "wet_wipes_pack" -> {
            drawGroundShadow()
            val bg = if (artKey == "diapers_pack") Color(0xFF0D9488) else Color(0xFF38BDF8)
            drawRoundRect(bg, Offset(cx - u * 0.30f, cy - u * 0.22f), Size(u * 0.60f, u * 0.46f), CornerRadius(u * 0.10f))
            drawCircle(Color(0xFFFEF3C7), u * 0.12f, Offset(cx, cy + u * 0.02f))
            return true
        }

        "surgical_mask" -> {
            drawGroundShadow()
            // Ear loops
            drawArc(Color(0xFF94A3B8), 90f, 180f, false, Offset(cx - u * 0.36f, cy - u * 0.14f), Size(u * 0.14f, u * 0.28f), style = Stroke(u * 0.025f))
            drawArc(Color(0xFF94A3B8), -90f, 180f, false, Offset(cx + u * 0.22f, cy - u * 0.14f), Size(u * 0.14f, u * 0.28f), style = Stroke(u * 0.025f))
            // Pleated sky-blue mask body
            drawRoundRect(Color(0xFF38BDF8), Offset(cx - u * 0.26f, cy - u * 0.18f), Size(u * 0.52f, u * 0.36f), CornerRadius(u * 0.07f))
            drawLine(Color(0xFF0284C7), Offset(cx - u * 0.22f, cy - u * 0.06f), Offset(cx + u * 0.22f, cy - u * 0.06f), u * 0.02f)
            drawLine(Color(0xFF0284C7), Offset(cx - u * 0.22f, cy + u * 0.06f), Offset(cx + u * 0.22f, cy + u * 0.06f), u * 0.02f)
            return true
        }

        "panadol_box", "allergy_medicine_box", "bandages_box", "alcohol_swabs_box" -> {
            drawGroundShadow()
            val (boxC, accentC) = when (artKey) {
                "panadol_box" -> Color(0xFF1D4ED8) to Color(0xFFFFFFFF)
                "bandages_box" -> Color(0xFFDC2626) to Color(0xFFFEF3C7)
                "alcohol_swabs_box" -> Color(0xFF0EA5E9) to Color(0xFFFFFFFF)
                else -> Color(0xFF0D9488) to Color(0xFFFFFFFF)
            }
            drawRoundRect(boxC, Offset(cx - u * 0.30f, cy - u * 0.20f), Size(u * 0.60f, u * 0.42f), CornerRadius(u * 0.08f))
            drawRoundRect(accentC, Offset(cx - u * 0.24f, cy - u * 0.10f), Size(u * 0.48f, u * 0.18f), CornerRadius(u * 0.04f))
            // Pill icon on corner
            drawRoundRect(Color(0xFFEF4444), Offset(cx + u * 0.10f, cy + u * 0.10f), Size(u * 0.18f, u * 0.09f), CornerRadius(u * 0.045f))
            return true
        }

        "bp_medicine_blister" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFE2E8F0), Offset(cx - u * 0.26f, cy - u * 0.22f), Size(u * 0.52f, u * 0.46f), CornerRadius(u * 0.07f))
            drawRoundRect(Color(0xFF94A3B8), Offset(cx - u * 0.26f, cy - u * 0.22f), Size(u * 0.52f, u * 0.46f), CornerRadius(u * 0.07f), style = Stroke(u * 0.02f))
            for (dx in listOf(-0.12f, 0.12f)) {
                for (dy in listOf(-0.10f, 0.10f)) {
                    drawCircle(Color(0xFFFFFFFF), u * 0.075f, Offset(cx + u * dx, cy + u * dy))
                    drawCircle(Color(0xFFCBD5E1), u * 0.075f, Offset(cx + u * dx, cy + u * dy), style = Stroke(u * 0.015f))
                }
            }
            return true
        }

        "vitamin_d_bottle", "vitamin_c_tube" -> {
            drawGroundShadow()
            val (bodyC, capC) = if (artKey == "vitamin_c_tube") Color(0xFFF97316) to Color(0xFFFFFFFF) else Color(0xFF92400E) to Color(0xFF16A34A)
            drawRoundRect(capC, Offset(cx - u * 0.13f, cy - u * 0.34f), Size(u * 0.26f, u * 0.09f), CornerRadius(u * 0.04f))
            drawRoundRect(bodyC, Offset(cx - u * 0.18f, cy - u * 0.25f), Size(u * 0.36f, u * 0.55f), CornerRadius(u * 0.09f))
            drawRoundRect(Color(0xFFFEF08A), Offset(cx - u * 0.15f, cy - u * 0.06f), Size(u * 0.30f, u * 0.20f), CornerRadius(u * 0.04f))
            return true
        }

        "eye_drops_bottle" -> {
            drawGroundShadow()
            // Sterile dropper bottle (UniFresh style)
            val tip = Path().apply {
                moveTo(cx - u * 0.06f, cy - u * 0.22f)
                lineTo(cx, cy - u * 0.38f)
                lineTo(cx + u * 0.06f, cy - u * 0.22f)
                close()
            }
            drawPath(tip, Color(0xFF0EA5E9))
            drawRoundRect(Color(0xFFFFFFFF), Offset(cx - u * 0.16f, cy - u * 0.22f), Size(u * 0.32f, u * 0.50f), CornerRadius(u * 0.10f))
            drawRoundRect(Color(0xFFCBD5E1), Offset(cx - u * 0.16f, cy - u * 0.22f), Size(u * 0.32f, u * 0.50f), CornerRadius(u * 0.10f), style = Stroke(u * 0.02f))
            drawRoundRect(Color(0xFF0284C7), Offset(cx - u * 0.14f, cy - u * 0.04f), Size(u * 0.28f, u * 0.16f), CornerRadius(u * 0.04f))
            return true
        }
    }
    return false
}
