package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.components.art.drawGroceryPackArt
import com.example.ui.components.art.drawGroundShadow
import com.example.ui.components.art.drawHouseholdCareArt
import com.example.ui.components.art.drawProduceArt
import com.example.ui.theme.MaqadiThemeExtras

@Composable
fun ProductVisualTile(
    artKey: String,
    contentDescription: String,
    emoji: String,
    badgeText: String = "",
    emojiSize: TextUnit = 42.sp,
    cornerRadius: Dp = 16.dp,
    showBadge: Boolean = true,
    modifier: Modifier = Modifier
) {
    val extendedColors = MaqadiThemeExtras.colors
    val isDark = extendedColors.isDark
    val isFrozen = badgeText == "مجمد"
    val isDaqqaPhoto = artKey == "daqqa_packed"
    val shape = RoundedCornerShape(cornerRadius)

    val stageBackground = when {
        // The bundled Daqqa packaged minced beef photo has a clean pure white studio backdrop
        isDaqqaPhoto -> Color.White
        isDark && isFrozen -> Color(0xFF152936)
        isDark -> Color(0xFF1D2B25)
        isFrozen -> Color(0xFFF6FBFF)
        else -> Color.White
    }

    val stageBorder = when {
        isDark && isFrozen -> Color(0xFF23445A)
        isDark -> Color(0xFF2B3F36)
        isFrozen -> Color(0xFFD6ECFC)
        else -> Color(0xFFEAEFED)
    }

    Box(
        modifier = modifier
            .clip(shape)
            .background(stageBackground)
            .border(width = 1.dp, color = stageBorder, shape = shape),
        contentAlignment = Alignment.Center
    ) {
        when {
            isDaqqaPhoto -> {
                val previewPainter = if (LocalInspectionMode.current) {
                    painterResource(id = R.drawable.img_daqqa_packed_1798794718761)
                } else {
                    null
                }
                AsyncImage(
                    model = R.drawable.img_daqqa_packed_1798794718761,
                    contentDescription = contentDescription,
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(4.dp)
                )
            }

            artKey.isNotBlank() -> {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp)
                        .semantics { this.contentDescription = contentDescription }
                ) {
                    val drawn = drawProduceArt(artKey) ||
                        drawGroceryPackArt(artKey) ||
                        drawHouseholdCareArt(artKey)
                    if (!drawn) {
                        drawFallbackSupermarketBag()
                    }
                }
            }

            else -> {
                Text(
                    text = emoji.ifBlank { "🛍️" },
                    fontSize = emojiSize,
                    modifier = Modifier.semantics {
                        this.contentDescription = contentDescription
                    }
                )
            }
        }

        // Frozen Badge (❄️ مجمد) for frozen products like Daqqa
        if (showBadge && badgeText.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = extendedColors.frozenBadgeContainer.copy(alpha = 0.94f),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(6.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AcUnit,
                        contentDescription = null,
                        tint = extendedColors.frozenBadgeContent,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = extendedColors.frozenBadgeContent
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawFallbackSupermarketBag() {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val u = minOf(size.width, size.height)

    drawGroundShadow(yFactor = 0.85f, widthFactor = 0.54f)

    // Bag handle
    drawArc(
        color = Color(0xFF047857),
        startAngle = 180f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(cx - u * 0.13f, cy - u * 0.34f),
        size = Size(u * 0.26f, u * 0.22f),
        style = Stroke(width = u * 0.048f, cap = StrokeCap.Round)
    )

    // Crisp grocery bag body
    drawRoundRect(
        brush = Brush.verticalGradient(listOf(Color(0xFF10B981), Color(0xFF059669))),
        topLeft = Offset(cx - u * 0.24f, cy - u * 0.20f),
        size = Size(u * 0.48f, u * 0.50f),
        cornerRadius = CornerRadius(u * 0.09f)
    )

    // Accent label band
    drawRoundRect(
        color = Color(0xFFECFDF5),
        topLeft = Offset(cx - u * 0.16f, cy - u * 0.04f),
        size = Size(u * 0.32f, u * 0.16f),
        cornerRadius = CornerRadius(u * 0.05f)
    )
}
