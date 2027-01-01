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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal fun DrawScope.drawGroundShadow(yFactor: Float = 0.84f, widthFactor: Float = 0.56f) {
    val ow = size.width * widthFactor
    val oh = size.height * 0.11f
    drawOval(
        color = Color(0x18000000),
        topLeft = Offset((size.width - ow) / 2f, size.height * yFactor - oh / 2f),
        size = Size(ow, oh)
    )
}

internal fun DrawScope.drawProduceArt(artKey: String): Boolean {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val u = minOf(w, h)

    when (artKey) {
        "tomato", "cherry_tomato" -> {
            drawGroundShadow()
            val isCherry = artKey == "cherry_tomato"
            if (isCherry) {
                val positions = listOf(
                    Offset(cx - u * 0.17f, cy + u * 0.08f),
                    Offset(cx + u * 0.17f, cy + u * 0.08f),
                    Offset(cx, cy - u * 0.10f)
                )
                drawLine(Color(0xFF2E7D32), Offset(cx, cy - u * 0.30f), Offset(cx, cy + u * 0.02f), strokeWidth = u * 0.035f, cap = StrokeCap.Round)
                positions.forEach { pos ->
                    drawGlossyTomato(pos, u * 0.17f)
                }
            } else {
                drawGlossyTomato(Offset(cx - u * 0.14f, cy + u * 0.05f), u * 0.24f)
                drawGlossyTomato(Offset(cx + u * 0.15f, cy + u * 0.08f), u * 0.22f)
            }
            return true
        }

        "onion", "beetroot", "radish" -> {
            drawGroundShadow()
            val (topC, botC, stemC) = when (artKey) {
                "beetroot" -> Triple(Color(0xFF9D174D), Color(0xFF500724), Color(0xFF15803D))
                "radish" -> Triple(Color(0xFFE11D48), Color(0xFFFFF1F2), Color(0xFF16A34A))
                else -> Triple(Color(0xFFD97706), Color(0xFF92400E), Color(0xFF65A30D))
            }
            // Leaves/stem
            drawLine(stemC, Offset(cx, cy - u * 0.22f), Offset(cx - u * 0.06f, cy - u * 0.38f), u * 0.045f, StrokeCap.Round)
            drawLine(stemC, Offset(cx, cy - u * 0.22f), Offset(cx + u * 0.06f, cy - u * 0.37f), u * 0.045f, StrokeCap.Round)
            // Bulb
            drawOval(
                brush = Brush.radialGradient(listOf(topC, botC), Offset(cx - u * 0.08f, cy - u * 0.04f), u * 0.36f),
                topLeft = Offset(cx - u * 0.27f, cy - u * 0.20f),
                size = Size(u * 0.54f, u * 0.48f)
            )
            // Papery vertical contour arcs
            drawArc(
                color = Color.White.copy(alpha = 0.24f),
                startAngle = -60f,
                sweepAngle = 120f,
                useCenter = false,
                topLeft = Offset(cx - u * 0.16f, cy - u * 0.18f),
                size = Size(u * 0.32f, u * 0.44f),
                style = Stroke(u * 0.02f)
            )
            drawCircle(Color.White.copy(alpha = 0.32f), u * 0.06f, Offset(cx - u * 0.11f, cy - u * 0.06f))
            return true
        }

        "potato", "sweet_potato", "ginger" -> {
            drawGroundShadow()
            when (artKey) {
                "sweet_potato" -> {
                    rotate(-18f, Offset(cx, cy)) {
                        drawOval(
                            brush = Brush.linearGradient(listOf(Color(0xFFC2410C), Color(0xFF9A3412))),
                            topLeft = Offset(cx - u * 0.34f, cy - u * 0.16f),
                            size = Size(u * 0.68f, u * 0.32f)
                        )
                    }
                    // Cut orange sweet potato slice
                    drawCircle(Color(0xFF9A3412), u * 0.15f, Offset(cx + u * 0.16f, cy + u * 0.13f))
                    drawCircle(Color(0xFFFB923C), u * 0.125f, Offset(cx + u * 0.16f, cy + u * 0.13f))
                }
                "ginger" -> {
                    val gingerBrush = Brush.linearGradient(listOf(Color(0xFFE5C07B), Color(0xFFB58947)))
                    drawRoundRect(gingerBrush, Offset(cx - u * 0.30f, cy - u * 0.08f), Size(u * 0.56f, u * 0.24f), CornerRadius(u * 0.12f))
                    drawRoundRect(gingerBrush, Offset(cx - u * 0.12f, cy - u * 0.26f), Size(u * 0.20f, u * 0.28f), CornerRadius(u * 0.10f))
                    drawRoundRect(gingerBrush, Offset(cx + u * 0.10f, cy - u * 0.22f), Size(u * 0.18f, u * 0.26f), CornerRadius(u * 0.09f))
                    drawCircle(Color(0xFFFEF08A), u * 0.06f, Offset(cx + u * 0.25f, cy + u * 0.04f))
                }
                else -> {
                    rotate(-12f, Offset(cx - u * 0.06f, cy - u * 0.04f)) {
                        drawOval(
                            brush = Brush.radialGradient(listOf(Color(0xFFE5B982), Color(0xFFB88346))),
                            topLeft = Offset(cx - u * 0.32f, cy - u * 0.20f),
                            size = Size(u * 0.48f, u * 0.34f)
                        )
                    }
                    rotate(14f, Offset(cx + u * 0.10f, cy + u * 0.10f)) {
                        drawOval(
                            brush = Brush.radialGradient(listOf(Color(0xFFDFB077), Color(0xFFA9753B))),
                            topLeft = Offset(cx - u * 0.10f, cy - u * 0.06f),
                            size = Size(u * 0.44f, u * 0.32f)
                        )
                    }
                    drawCircle(Color(0xFF8C5D2B), u * 0.018f, Offset(cx - u * 0.14f, cy - u * 0.05f))
                    drawCircle(Color(0xFF8C5D2B), u * 0.015f, Offset(cx + u * 0.16f, cy + u * 0.09f))
                }
            }
            return true
        }

        "garlic" -> {
            drawGroundShadow()
            drawLine(Color(0xFFD6CFC4), Offset(cx, cy - u * 0.20f), Offset(cx, cy - u * 0.36f), u * 0.06f, StrokeCap.Round)
            val cloveBrush = Brush.radialGradient(listOf(Color(0xFFFFFFFF), Color(0xFFE7E2DA)))
            drawOval(cloveBrush, Offset(cx - u * 0.28f, cy - u * 0.16f), Size(u * 0.24f, u * 0.42f))
            drawOval(cloveBrush, Offset(cx + u * 0.04f, cy - u * 0.16f), Size(u * 0.24f, u * 0.42f))
            drawOval(
                Brush.radialGradient(listOf(Color(0xFFFFFFFF), Color(0xFFEBE6DE))),
                Offset(cx - u * 0.15f, cy - u * 0.20f),
                Size(u * 0.30f, u * 0.48f)
            )
            drawArc(Color(0xFFD6CEC2), 20f, 140f, false, Offset(cx - u * 0.26f, cy - u * 0.16f), Size(u * 0.52f, u * 0.44f), style = Stroke(u * 0.018f))
            return true
        }

        "cucumber", "zucchini" -> {
            drawGroundShadow()
            val isZucchini = artKey == "zucchini"
            val darkC = if (isZucchini) Color(0xFF4D7C0F) else Color(0xFF14532D)
            val lightC = if (isZucchini) Color(0xFFA3E635) else Color(0xFF22C55E)
            rotate(-22f, Offset(cx - u * 0.04f, cy)) {
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(lightC, darkC)),
                    topLeft = Offset(cx - u * 0.36f, cy - u * 0.11f),
                    size = Size(u * 0.68f, u * 0.22f),
                    cornerRadius = CornerRadius(u * 0.11f)
                )
                if (isZucchini) {
                    // Woody zucchini cap stem
                    drawRoundRect(Color(0xFF65A30D), Offset(cx - u * 0.42f, cy - u * 0.05f), Size(u * 0.09f, u * 0.10f), CornerRadius(u * 0.03f))
                }
            }
            // Fresh cut cross-section slice
            val sliceCenter = Offset(cx + u * 0.19f, cy + u * 0.15f)
            drawCircle(darkC, u * 0.14f, sliceCenter)
            drawCircle(if (isZucchini) Color(0xFFFEF9C3) else Color(0xFFDCFCE7), u * 0.115f, sliceCenter)
            if (!isZucchini) {
                for (a in 0 until 6) {
                    val rad = a * PI / 3.0
                    drawCircle(Color(0xFF86EFAC), u * 0.015f, Offset(sliceCenter.x + (cos(rad) * u * 0.05f).toFloat(), sliceCenter.y + (sin(rad) * u * 0.05f).toFloat()))
                }
            }
            return true
        }

        "bell_pepper_green", "bell_pepper_mix" -> {
            drawGroundShadow()
            if (artKey == "bell_pepper_mix") {
                drawBellPepper(Offset(cx - u * 0.16f, cy + u * 0.04f), u * 0.42f, Color(0xFFEF4444), Color(0xFFB91C1C))
                drawBellPepper(Offset(cx + u * 0.16f, cy + u * 0.06f), u * 0.42f, Color(0xFFFACC15), Color(0xFFCA8A04))
            } else {
                drawBellPepper(Offset(cx, cy + u * 0.04f), u * 0.56f, Color(0xFF22C55E), Color(0xFF15803D))
            }
            return true
        }

        "eggplant" -> {
            drawGroundShadow()
            rotate(-18f, Offset(cx, cy)) {
                drawOval(
                    brush = Brush.radialGradient(listOf(Color(0xFF7E22CE), Color(0xFF3B0764)), Offset(cx - u * 0.08f, cy), u * 0.40f),
                    topLeft = Offset(cx - u * 0.22f, cy - u * 0.26f),
                    size = Size(u * 0.44f, u * 0.56f)
                )
                drawOval(Color.White.copy(alpha = 0.26f), Offset(cx - u * 0.12f, cy - u * 0.08f), Size(u * 0.07f, u * 0.24f))
                // Green calyx cap
                val cap = Path().apply {
                    moveTo(cx - u * 0.14f, cy - u * 0.18f)
                    lineTo(cx, cy - u * 0.34f)
                    lineTo(cx + u * 0.14f, cy - u * 0.18f)
                    lineTo(cx + u * 0.05f, cy - u * 0.14f)
                    lineTo(cx, cy - u * 0.21f)
                    lineTo(cx - u * 0.05f, cy - u * 0.14f)
                    close()
                }
                drawPath(cap, Color(0xFF16A34A))
            }
            return true
        }

        "carrot" -> {
            drawGroundShadow()
            rotate(-28f, Offset(cx, cy)) {
                val body = Path().apply {
                    moveTo(cx - u * 0.13f, cy - u * 0.22f)
                    lineTo(cx + u * 0.13f, cy - u * 0.22f)
                    lineTo(cx + u * 0.02f, cy + u * 0.34f)
                    lineTo(cx - u * 0.02f, cy + u * 0.34f)
                    close()
                }
                drawPath(body, Brush.horizontalGradient(listOf(Color(0xFFFB923C), Color(0xFFEA580C))))
                // Leafy tops
                drawLine(Color(0xFF16A34A), Offset(cx, cy - u * 0.22f), Offset(cx - u * 0.10f, cy - u * 0.38f), u * 0.04f, StrokeCap.Round)
                drawLine(Color(0xFF22C55E), Offset(cx, cy - u * 0.22f), Offset(cx, cy - u * 0.40f), u * 0.04f, StrokeCap.Round)
                drawLine(Color(0xFF16A34A), Offset(cx, cy - u * 0.22f), Offset(cx + u * 0.10f, cy - u * 0.38f), u * 0.04f, StrokeCap.Round)
                // Horizontal carrot grooves
                drawLine(Color(0xFFC2410C), Offset(cx - u * 0.08f, cy - u * 0.10f), Offset(cx + u * 0.05f, cy - u * 0.10f), u * 0.02f, StrokeCap.Round)
                drawLine(Color(0xFFC2410C), Offset(cx - u * 0.06f, cy + u * 0.04f), Offset(cx + u * 0.04f, cy + u * 0.04f), u * 0.02f, StrokeCap.Round)
            }
            return true
        }

        "chili_green" -> {
            drawGroundShadow()
            drawChiliPod(Offset(cx - u * 0.06f, cy), u * 0.56f, Color(0xFF16A34A), Color(0xFF14532D), -18f)
            drawChiliPod(Offset(cx + u * 0.10f, cy + u * 0.04f), u * 0.48f, Color(0xFF22C55E), Color(0xFF15803D), 12f)
            return true
        }

        "lettuce", "cabbage", "herb_coriander", "herb_mint", "herb_molokhia",
        "herb_parsley", "herb_arugula", "herb_dill", "herb_spinach" -> {
            drawGroundShadow()
            when (artKey) {
                "cabbage" -> {
                    drawCircle(Brush.radialGradient(listOf(Color(0xFFBBF7D0), Color(0xFF4ADE80))), u * 0.29f, Offset(cx, cy + u * 0.02f))
                    drawArc(Color(0xFF15803D).copy(alpha = 0.35f), 20f, 190f, false, Offset(cx - u * 0.22f, cy - u * 0.18f), Size(u * 0.44f, u * 0.40f), style = Stroke(u * 0.03f, cap = StrokeCap.Round))
                    drawArc(Color(0xFFFFFFFF).copy(alpha = 0.6f), 190f, 120f, false, Offset(cx - u * 0.15f, cy - u * 0.12f), Size(u * 0.30f, u * 0.28f), style = Stroke(u * 0.025f, cap = StrokeCap.Round))
                }
                "lettuce" -> {
                    val leafOffsets = listOf(
                        Offset(cx - u * 0.14f, cy - u * 0.06f),
                        Offset(cx + u * 0.14f, cy - u * 0.06f),
                        Offset(cx, cy - u * 0.14f),
                        Offset(cx - u * 0.10f, cy + u * 0.08f),
                        Offset(cx + u * 0.10f, cy + u * 0.08f),
                        Offset(cx, cy + u * 0.04f)
                    )
                    leafOffsets.forEachIndexed { idx, p ->
                        drawCircle(if (idx % 2 == 0) Color(0xFF4ADE80) else Color(0xFF22C55E), u * 0.17f, p)
                    }
                    drawCircle(Color(0xFFDCFCE7), u * 0.11f, Offset(cx, cy + u * 0.08f))
                }
                else -> {
                    // Tied fresh herb bunch with distinct foliage hue
                    val leafColor = when (artKey) {
                        "herb_mint" -> Color(0xFF10B981)
                        "herb_molokhia" -> Color(0xFF15803D)
                        "herb_spinach" -> Color(0xFF166534)
                        "herb_arugula" -> Color(0xFF22C55E)
                        else -> Color(0xFF16A34A)
                    }
                    // Stems + tie band
                    for (dx in listOf(-0.07f, 0f, 0.07f)) {
                        drawLine(Color(0xFF4D7C0F), Offset(cx + u * dx * 0.5f, cy + u * 0.30f), Offset(cx + u * dx * 2.2f, cy - u * 0.06f), u * 0.035f, StrokeCap.Round)
                    }
                    drawRoundRect(Color(0xFFDC2626), Offset(cx - u * 0.10f, cy + u * 0.14f), Size(u * 0.20f, u * 0.055f), CornerRadius(u * 0.02f))
                    // Cluster of leaves
                    val leaves = listOf(
                        Offset(cx, cy - u * 0.18f),
                        Offset(cx - u * 0.16f, cy - u * 0.10f),
                        Offset(cx + u * 0.16f, cy - u * 0.10f),
                        Offset(cx - u * 0.12f, cy + u * 0.02f),
                        Offset(cx + u * 0.12f, cy + u * 0.02f),
                        Offset(cx, cy - u * 0.04f)
                    )
                    leaves.forEachIndexed { i, p ->
                        drawOval(if (i % 2 == 0) leafColor else leafColor.copy(alpha = 0.85f), Offset(p.x - u * 0.11f, p.y - u * 0.09f), Size(u * 0.22f, u * 0.18f))
                    }
                }
            }
            return true
        }

        "leek", "spring_onion" -> {
            drawGroundShadow()
            rotate(-24f, Offset(cx, cy)) {
                for (offset in listOf(-0.08f, 0.08f)) {
                    drawRoundRect(Color(0xFFF3F4F6), Offset(cx + u * offset - u * 0.05f, cy + u * 0.04f), Size(u * 0.10f, u * 0.28f), CornerRadius(u * 0.05f))
                    drawRoundRect(Color(0xFF16A34A), Offset(cx + u * offset - u * 0.05f, cy - u * 0.30f), Size(u * 0.10f, u * 0.36f), CornerRadius(u * 0.04f))
                }
            }
            return true
        }

        "lime_small", "lemon_large", "dried_lime" -> {
            drawGroundShadow()
            when (artKey) {
                "dried_lime" -> {
                    drawCircle(Brush.radialGradient(listOf(Color(0xFF57534E), Color(0xFF1C1917))), u * 0.22f, Offset(cx - u * 0.10f, cy + u * 0.02f))
                    drawCircle(Brush.radialGradient(listOf(Color(0xFF44403C), Color(0xFF0C0A09))), u * 0.20f, Offset(cx + u * 0.14f, cy + u * 0.08f))
                }
                "lime_small" -> {
                    drawCircle(Brush.radialGradient(listOf(Color(0xFF84CC16), Color(0xFF3F6212))), u * 0.21f, Offset(cx - u * 0.12f, cy + u * 0.02f))
                    // Halved lime showing segments
                    val halfC = Offset(cx + u * 0.14f, cy + u * 0.09f)
                    drawCircle(Color(0xFF4D7C0F), u * 0.18f, halfC)
                    drawCircle(Color(0xFFECFCCB), u * 0.155f, halfC)
                    drawCircle(Color(0xFFBEF264), u * 0.125f, halfC)
                }
                else -> {
                    rotate(-18f, Offset(cx, cy)) {
                        drawOval(Brush.radialGradient(listOf(Color(0xFFFEF08A), Color(0xFFEAB308))), Offset(cx - u * 0.30f, cy - u * 0.19f), Size(u * 0.60f, u * 0.38f))
                        drawCircle(Color(0xFFEAB308), u * 0.055f, Offset(cx - u * 0.30f, cy))
                        drawCircle(Color(0xFFEAB308), u * 0.055f, Offset(cx + u * 0.30f, cy))
                        drawOval(Color.White.copy(alpha = 0.35f), Offset(cx - u * 0.12f, cy - u * 0.12f), Size(u * 0.20f, u * 0.07f))
                    }
                }
            }
            return true
        }

        "okra", "green_beans" -> {
            drawGroundShadow()
            for (angle in listOf(-25f, 0f, 22f)) {
                rotate(angle, Offset(cx, cy)) {
                    drawRoundRect(
                        Brush.verticalGradient(listOf(Color(0xFF4ADE80), Color(0xFF15803D))),
                        Offset(cx - u * 0.05f, cy - u * 0.28f),
                        Size(u * 0.10f, u * 0.56f),
                        CornerRadius(u * 0.05f)
                    )
                }
            }
            return true
        }

        "broccoli", "cauliflower" -> {
            drawGroundShadow()
            val isCauli = artKey == "cauliflower"
            drawRoundRect(Color(0xFF4ADE80), Offset(cx - u * 0.08f, cy + u * 0.04f), Size(u * 0.16f, u * 0.26f), CornerRadius(u * 0.05f))
            val crownC = if (isCauli) Color(0xFFF5F5F4) else Color(0xFF15803D)
            val crownHi = if (isCauli) Color(0xFFFFFFFF) else Color(0xFF22C55E)
            listOf(
                Offset(cx - u * 0.17f, cy - u * 0.04f),
                Offset(cx + u * 0.17f, cy - u * 0.04f),
                Offset(cx - u * 0.08f, cy - u * 0.16f),
                Offset(cx + u * 0.08f, cy - u * 0.16f),
                Offset(cx, cy - u * 0.04f)
            ).forEachIndexed { idx, p ->
                drawCircle(if (idx % 2 == 0) crownC else crownHi, u * 0.15f, p)
            }
            return true
        }

        "mushroom" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFFE7E5E4), Offset(cx - u * 0.11f, cy), Size(u * 0.22f, u * 0.26f), CornerRadius(u * 0.08f))
            drawArc(Brush.verticalGradient(listOf(Color(0xFFFFFFFF), Color(0xFFD6D3D1))), 180f, 180f, true, Offset(cx - u * 0.28f, cy - u * 0.26f), Size(u * 0.56f, u * 0.52f))
            return true
        }

        "corn" -> {
            drawGroundShadow()
            rotate(-18f, Offset(cx, cy)) {
                drawOval(Brush.verticalGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308))), Offset(cx - u * 0.14f, cy - u * 0.30f), Size(u * 0.28f, u * 0.58f))
                // Green husks
                drawOval(Color(0xFF22C55E), Offset(cx - u * 0.22f, cy - u * 0.02f), Size(u * 0.18f, u * 0.34f))
                drawOval(Color(0xFF16A34A), Offset(cx + u * 0.04f, cy - u * 0.02f), Size(u * 0.18f, u * 0.34f))
            }
            return true
        }

        "pumpkin" -> {
            drawGroundShadow()
            drawRoundRect(Color(0xFF15803D), Offset(cx - u * 0.04f, cy - u * 0.32f), Size(u * 0.08f, u * 0.14f), CornerRadius(u * 0.03f))
            drawOval(Color(0xFFEA580C), Offset(cx - u * 0.30f, cy - u * 0.18f), Size(u * 0.32f, u * 0.44f))
            drawOval(Color(0xFFEA580C), Offset(cx - u * 0.02f, cy - u * 0.18f), Size(u * 0.32f, u * 0.44f))
            drawOval(Color(0xFFFB923C), Offset(cx - u * 0.18f, cy - u * 0.20f), Size(u * 0.36f, u * 0.48f))
            return true
        }

        // --- FRUITS ---
        "banana" -> {
            drawGroundShadow()
            val bananaPath = Path().apply {
                moveTo(cx - u * 0.26f, cy + u * 0.12f)
                quadraticTo(cx, cy + u * 0.30f, cx + u * 0.26f, cy - u * 0.20f)
                quadraticTo(cx + u * 0.12f, cy + u * 0.08f, cx - u * 0.26f, cy + u * 0.12f)
                close()
            }
            drawPath(bananaPath, Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFEAB308))))
            rotate(-14f, Offset(cx, cy)) {
                drawPath(bananaPath, Brush.linearGradient(listOf(Color(0xFFFEF08A), Color(0xFFFACC15))))
            }
            drawCircle(Color(0xFF78350F), u * 0.035f, Offset(cx + u * 0.26f, cy - u * 0.20f))
            return true
        }

        "apple_red", "apple_green", "pomegranate" -> {
            drawGroundShadow()
            val (hi, lo) = when (artKey) {
                "apple_green" -> Color(0xFF84CC16) to Color(0xFF4D7C0F)
                "pomegranate" -> Color(0xFFE11D48) to Color(0xFF881337)
                else -> Color(0xFFEF4444) to Color(0xFF991B1B)
            }
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.20f), Offset(cx + u * 0.04f, cy - u * 0.34f), u * 0.04f, StrokeCap.Round)
            if (artKey != "pomegranate") {
                drawOval(Color(0xFF22C55E), Offset(cx + u * 0.02f, cy - u * 0.34f), Size(u * 0.16f, u * 0.09f))
            }
            drawCircle(Brush.radialGradient(listOf(hi, lo), Offset(cx - u * 0.10f, cy - u * 0.08f), u * 0.38f), u * 0.27f, Offset(cx, cy + u * 0.04f))
            drawOval(Color.White.copy(alpha = 0.32f), Offset(cx - u * 0.16f, cy - u * 0.10f), Size(u * 0.08f, u * 0.16f))
            return true
        }

        "pear", "guava" -> {
            drawGroundShadow()
            val (hi, lo) = if (artKey == "guava") Color(0xFF86EFAC) to Color(0xFF22C55E) else Color(0xFFD9F99D) to Color(0xFF84CC16)
            drawLine(Color(0xFF78350F), Offset(cx, cy - u * 0.24f), Offset(cx + u * 0.03f, cy - u * 0.35f), u * 0.035f, StrokeCap.Round)
            drawCircle(Brush.radialGradient(listOf(hi, lo)), u * 0.15f, Offset(cx, cy - u * 0.10f))
            drawCircle(Brush.radialGradient(listOf(hi, lo)), u * 0.23f, Offset(cx, cy + u * 0.10f))
            return true
        }

        "orange", "tangerine", "peach", "nectarine", "apricot" -> {
            drawGroundShadow()
            val (hi, lo) = when (artKey) {
                "peach", "nectarine" -> Color(0xFFFB7185) to Color(0xFFEA580C)
                "apricot" -> Color(0xFFFDBA74) to Color(0xFFF97316)
                "tangerine" -> Color(0xFFFB923C) to Color(0xFFEA580C)
                else -> Color(0xFFFBBF24) to Color(0xFFEA580C)
            }
            drawCircle(Brush.radialGradient(listOf(hi, lo), Offset(cx - u * 0.08f, cy - u * 0.06f), u * 0.36f), u * 0.26f, Offset(cx - u * 0.04f, cy + u * 0.04f))
            drawOval(Color(0xFF16A34A), Offset(cx, cy - u * 0.30f), Size(u * 0.17f, u * 0.09f))
            if (artKey == "orange") {
                // Citrus slice beside orange
                val sC = Offset(cx + u * 0.19f, cy + u * 0.14f)
                drawCircle(Color(0xFFEA580C), u * 0.14f, sC)
                drawCircle(Color(0xFFFFEDD5), u * 0.12f, sC)
                drawCircle(Color(0xFFFB923C), u * 0.10f, sC)
            }
            return true
        }

        "mango" -> {
            drawGroundShadow()
            rotate(-22f, Offset(cx, cy)) {
                drawOval(
                    Brush.linearGradient(listOf(Color(0xFFEF4444), Color(0xFFF59E0B), Color(0xFF84CC16))),
                    Offset(cx - u * 0.28f, cy - u * 0.19f),
                    Size(u * 0.56f, u * 0.38f)
                )
            }
            return true
        }

        "grapes", "blueberry", "plum", "fig" -> {
            drawGroundShadow()
            if (artKey == "grapes") {
                drawLine(Color(0xFF15803D), Offset(cx, cy - u * 0.34f), Offset(cx, cy - u * 0.18f), u * 0.04f, StrokeCap.Round)
                val berries = listOf(
                    Offset(cx - u * 0.14f, cy - u * 0.10f), Offset(cx, cy - u * 0.12f), Offset(cx + u * 0.14f, cy - u * 0.10f),
                    Offset(cx - u * 0.10f, cy + u * 0.02f), Offset(cx + u * 0.06f, cy + u * 0.02f),
                    Offset(cx - u * 0.02f, cy + u * 0.14f), Offset(cx, cy + u * 0.24f)
                )
                berries.forEach { p ->
                    drawCircle(Brush.radialGradient(listOf(Color(0xFFA855F7), Color(0xFF581C87))), u * 0.095f, p)
                }
            } else {
                val (hi, lo) = if (artKey == "blueberry") Color(0xFF60A5FA) to Color(0xFF1E3A8A) else Color(0xFF9333EA) to Color(0xFF4C1D95)
                drawCircle(Brush.radialGradient(listOf(hi, lo)), u * 0.19f, Offset(cx - u * 0.11f, cy + u * 0.05f))
                drawCircle(Brush.radialGradient(listOf(hi, lo)), u * 0.19f, Offset(cx + u * 0.11f, cy + u * 0.05f))
                drawCircle(Brush.radialGradient(listOf(hi, lo)), u * 0.17f, Offset(cx, cy - u * 0.10f))
            }
            return true
        }

        "kiwi" -> {
            drawGroundShadow()
            drawOval(Color(0xFF92400E), Offset(cx - u * 0.28f, cy - u * 0.18f), Size(u * 0.40f, u * 0.36f))
            val sc = Offset(cx + u * 0.12f, cy + u * 0.08f)
            drawCircle(Color(0xFF78350F), u * 0.20f, sc)
            drawCircle(Color(0xFF84CC16), u * 0.175f, sc)
            drawCircle(Color(0xFFECFCCB), u * 0.065f, sc)
            for (a in 0 until 8) {
                val r = a * PI / 4.0
                drawCircle(Color(0xFF1C1917), u * 0.015f, Offset(sc.x + (cos(r) * u * 0.105f).toFloat(), sc.y + (sin(r) * u * 0.105f).toFloat()))
            }
            return true
        }

        "cantaloupe", "watermelon" -> {
            drawGroundShadow()
            if (artKey == "watermelon") {
                val tri = Path().apply {
                    moveTo(cx, cy - u * 0.28f)
                    lineTo(cx + u * 0.30f, cy + u * 0.20f)
                    quadraticTo(cx, cy + u * 0.34f, cx - u * 0.30f, cy + u * 0.20f)
                    close()
                }
                drawPath(tri, Color(0xFF15803D))
                val inner = Path().apply {
                    moveTo(cx, cy - u * 0.22f)
                    lineTo(cx + u * 0.24f, cy + u * 0.15f)
                    quadraticTo(cx, cy + u * 0.25f, cx - u * 0.24f, cy + u * 0.15f)
                    close()
                }
                drawPath(inner, Color(0xFFEF4444))
                listOf(Offset(cx - u * 0.07f, cy + u * 0.05f), Offset(cx + u * 0.07f, cy + u * 0.05f), Offset(cx, cy - u * 0.04f)).forEach {
                    drawCircle(Color(0xFF111827), u * 0.02f, it)
                }
            } else {
                drawCircle(Brush.radialGradient(listOf(Color(0xFFFEF3C7), Color(0xFFD97706))), u * 0.26f, Offset(cx - u * 0.05f, cy))
                drawArc(Color(0xFFFB923C), 20f, 160f, true, Offset(cx - u * 0.14f, cy - u * 0.08f), Size(u * 0.42f, u * 0.34f))
            }
            return true
        }

        "dates_rutab", "dates_tamr" -> {
            drawGroundShadow()
            val (hi, lo) = if (artKey == "dates_rutab") {
                Color(0xFFFACC15) to Color(0xFFB45309)
            } else {
                Color(0xFF78350F) to Color(0xFF291306)
            }
            listOf(
                Triple(cx - u * 0.14f, cy + u * 0.08f, -20f),
                Triple(cx + u * 0.14f, cy + u * 0.08f, 22f),
                Triple(cx, cy - u * 0.06f, 0f)
            ).forEach { (x, y, ang) ->
                rotate(ang, Offset(x, y)) {
                    drawOval(Brush.radialGradient(listOf(hi, lo)), Offset(x - u * 0.14f, y - u * 0.09f), Size(u * 0.28f, u * 0.18f))
                    drawOval(Color.White.copy(alpha = 0.24f), Offset(x - u * 0.07f, y - u * 0.05f), Size(u * 0.10f, u * 0.04f))
                }
            }
            return true
        }

        "strawberry", "raspberry", "cherry" -> {
            drawGroundShadow()
            if (artKey == "cherry") {
                drawLine(Color(0xFF15803D), Offset(cx - u * 0.14f, cy + u * 0.04f), Offset(cx, cy - u * 0.28f), u * 0.03f)
                drawLine(Color(0xFF15803D), Offset(cx + u * 0.14f, cy + u * 0.08f), Offset(cx, cy - u * 0.28f), u * 0.03f)
                drawCircle(Brush.radialGradient(listOf(Color(0xFFEF4444), Color(0xFF991B1B))), u * 0.14f, Offset(cx - u * 0.14f, cy + u * 0.10f))
                drawCircle(Brush.radialGradient(listOf(Color(0xFFEF4444), Color(0xFF991B1B))), u * 0.14f, Offset(cx + u * 0.14f, cy + u * 0.12f))
            } else {
                val berry = Path().apply {
                    moveTo(cx - u * 0.22f, cy - u * 0.12f)
                    quadraticTo(cx, cy - u * 0.22f, cx + u * 0.22f, cy - u * 0.12f)
                    quadraticTo(cx + u * 0.18f, cy + u * 0.22f, cx, cy + u * 0.30f)
                    quadraticTo(cx - u * 0.18f, cy + u * 0.22f, cx - u * 0.22f, cy - u * 0.12f)
                    close()
                }
                drawPath(berry, Brush.verticalGradient(listOf(Color(0xFFFB7185), Color(0xFFE11D48))))
                drawOval(Color(0xFF16A34A), Offset(cx - u * 0.14f, cy - u * 0.24f), Size(u * 0.28f, u * 0.10f))
            }
            return true
        }

        "pineapple" -> {
            drawGroundShadow()
            drawOval(Brush.verticalGradient(listOf(Color(0xFFFACC15), Color(0xFFCA8A04))), Offset(cx - u * 0.18f, cy - u * 0.08f), Size(u * 0.36f, u * 0.40f))
            val crown = Path().apply {
                moveTo(cx - u * 0.12f, cy - u * 0.06f)
                lineTo(cx - u * 0.16f, cy - u * 0.30f)
                lineTo(cx - u * 0.04f, cy - u * 0.16f)
                lineTo(cx, cy - u * 0.36f)
                lineTo(cx + u * 0.04f, cy - u * 0.16f)
                lineTo(cx + u * 0.16f, cy - u * 0.30f)
                lineTo(cx + u * 0.12f, cy - u * 0.06f)
                close()
            }
            drawPath(crown, Color(0xFF16A34A))
            return true
        }

        "avocado" -> {
            drawGroundShadow()
            drawOval(Color(0xFF14532D), Offset(cx - u * 0.22f, cy - u * 0.28f), Size(u * 0.44f, u * 0.56f))
            drawOval(Color(0xFFBEF264), Offset(cx - u * 0.17f, cy - u * 0.22f), Size(u * 0.34f, u * 0.46f))
            drawCircle(Brush.radialGradient(listOf(Color(0xFFB45309), Color(0xFF451A03))), u * 0.11f, Offset(cx, cy + u * 0.08f))
            return true
        }

        "coconut" -> {
            drawGroundShadow()
            drawCircle(Color(0xFF78350F), u * 0.24f, Offset(cx - u * 0.04f, cy + u * 0.02f))
            drawCircle(Color(0xFFFFFFFF), u * 0.18f, Offset(cx + u * 0.08f, cy + u * 0.06f))
            drawCircle(Color(0xFFE0F2FE), u * 0.11f, Offset(cx + u * 0.08f, cy + u * 0.06f))
            return true
        }
    }
    return false
}

private fun DrawScope.drawGlossyTomato(center: Offset, radius: Float) {
    drawCircle(
        brush = Brush.radialGradient(
            listOf(Color(0xFFFF5A5F), Color(0xFFDC2626), Color(0xFF991B1B)),
            center = Offset(center.x - radius * 0.3f, center.y - radius * 0.3f),
            radius = radius * 1.4f
        ),
        radius = radius,
        center = center
    )
    drawCircle(
        color = Color.White.copy(alpha = 0.35f),
        radius = radius * 0.22f,
        center = Offset(center.x - radius * 0.35f, center.y - radius * 0.30f)
    )
    // Green sepal star
    val top = Offset(center.x, center.y - radius * 0.85f)
    drawLine(Color(0xFF15803D), top, Offset(top.x - radius * 0.35f, top.y + radius * 0.18f), radius * 0.14f, StrokeCap.Round)
    drawLine(Color(0xFF15803D), top, Offset(top.x + radius * 0.35f, top.y + radius * 0.18f), radius * 0.14f, StrokeCap.Round)
    drawLine(Color(0xFF16A34A), top, Offset(top.x, top.y - radius * 0.28f), radius * 0.14f, StrokeCap.Round)
}

private fun DrawScope.drawBellPepper(center: Offset, sizePx: Float, hi: Color, lo: Color) {
    val lobeW = sizePx * 0.42f
    val lobeH = sizePx * 0.72f
    drawRoundRect(Brush.verticalGradient(listOf(hi, lo)), Offset(center.x - sizePx * 0.36f, center.y - lobeH * 0.46f), Size(lobeW, lobeH), CornerRadius(lobeW * 0.45f))
    drawRoundRect(Brush.verticalGradient(listOf(hi, lo)), Offset(center.x - sizePx * 0.06f, center.y - lobeH * 0.46f), Size(lobeW, lobeH), CornerRadius(lobeW * 0.45f))
    drawRoundRect(Brush.verticalGradient(listOf(hi, lo)), Offset(center.x - lobeW * 0.5f, center.y - lobeH * 0.50f), Size(lobeW, lobeH * 1.04f), CornerRadius(lobeW * 0.45f))
    drawLine(Color(0xFF166534), Offset(center.x, center.y - lobeH * 0.48f), Offset(center.x + sizePx * 0.06f, center.y - lobeH * 0.72f), sizePx * 0.09f, StrokeCap.Round)
}

private fun DrawScope.drawChiliPod(center: Offset, sizePx: Float, hi: Color, lo: Color, angle: Float) {
    rotate(angle, center) {
        val pod = Path().apply {
            moveTo(center.x - sizePx * 0.12f, center.y - sizePx * 0.32f)
            quadraticTo(center.x + sizePx * 0.16f, center.y - sizePx * 0.22f, center.x + sizePx * 0.06f, center.y + sizePx * 0.36f)
            quadraticTo(center.x - sizePx * 0.18f, center.y + sizePx * 0.12f, center.x - sizePx * 0.12f, center.y - sizePx * 0.32f)
            close()
        }
        drawPath(pod, Brush.verticalGradient(listOf(hi, lo)))
        drawLine(Color(0xFF3F6212), Offset(center.x - sizePx * 0.04f, center.y - sizePx * 0.30f), Offset(center.x - sizePx * 0.10f, center.y - sizePx * 0.46f), sizePx * 0.06f, StrokeCap.Round)
    }
}
