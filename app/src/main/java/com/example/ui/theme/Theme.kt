package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class MaqadiExtendedColors(
    val headerStart: Color,
    val headerEnd: Color,
    val selectedCardContainer: Color,
    val selectedCardBorder: Color,
    val noteContainer: Color,
    val noteContent: Color,
    val frozenBadgeContainer: Color,
    val frozenBadgeContent: Color,
    val whatsappGreen: Color,
    val whatsappOnGreen: Color,
    val isDark: Boolean
)

private val LightExtendedColors = MaqadiExtendedColors(
    headerStart = EmeraldBrightAccent,
    headerEnd = EmeraldDeepHeader,
    selectedCardContainer = SelectedCardMintLight,
    selectedCardBorder = SelectedCardBorderLight,
    noteContainer = NoteAmberBgLight,
    noteContent = NoteAmberTextLight,
    frozenBadgeContainer = FrozenBadgeBgLight,
    frozenBadgeContent = FrozenBadgeTextLight,
    whatsappGreen = WhatsAppBrandGreen,
    whatsappOnGreen = WhatsAppOnBrand,
    isDark = false
)

private val DarkExtendedColors = MaqadiExtendedColors(
    headerStart = EmeraldBrightAccentDark,
    headerEnd = EmeraldDeepHeaderDark,
    selectedCardContainer = SelectedCardMintDark,
    selectedCardBorder = SelectedCardBorderDark,
    noteContainer = NoteAmberBgDark,
    noteContent = NoteAmberTextDark,
    frozenBadgeContainer = FrozenBadgeBgDark,
    frozenBadgeContent = FrozenBadgeTextDark,
    whatsappGreen = WhatsAppBrandGreen,
    whatsappOnGreen = WhatsAppOnBrand,
    isDark = true
)

val LocalMaqadiColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = EmeraldOnPrimary,
    primaryContainer = EmeraldPrimaryContainer,
    onPrimaryContainer = EmeraldOnPrimaryContainer,
    secondary = CitrusCoralSecondary,
    onSecondary = CitrusCoralOnSecondary,
    secondaryContainer = CitrusCoralContainer,
    onSecondaryContainer = CitrusCoralOnContainer,
    tertiary = TealTertiary,
    onTertiary = TealOnTertiary,
    tertiaryContainer = TealTertiaryContainer,
    onTertiaryContainer = TealOnTertiaryContainer,
    background = MarketCanvasBackground,
    onBackground = InkOnSurface,
    surface = PureCardSurface,
    onSurface = InkOnSurface,
    surfaceVariant = SoftCoolSurfaceVariant,
    onSurfaceVariant = MutedSlateOnSurfaceVariant,
    outline = CrispCardOutline,
    outlineVariant = SoftDividerOutlineVariant,
    error = CoralError,
    onError = CoralOnError,
    errorContainer = CoralErrorContainer,
    onErrorContainer = CoralOnErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldPrimaryDark,
    onPrimary = EmeraldOnPrimaryDark,
    primaryContainer = EmeraldPrimaryContainerDark,
    onPrimaryContainer = EmeraldOnPrimaryContainerDark,
    secondary = CitrusCoralSecondaryDark,
    onSecondary = CitrusCoralOnSecondaryDark,
    secondaryContainer = CitrusCoralContainerDark,
    onSecondaryContainer = CitrusCoralOnContainerDark,
    tertiary = TealTertiary,
    onTertiary = TealOnTertiary,
    tertiaryContainer = TealOnTertiaryContainer,
    onTertiaryContainer = TealTertiaryContainer,
    background = DarkForestBackground,
    onBackground = LightInkOnSurfaceDark,
    surface = DarkForestSurface,
    onSurface = LightInkOnSurfaceDark,
    surfaceVariant = DarkForestSurfaceVariant,
    onSurfaceVariant = MutedSageOnSurfaceVariantDark,
    outline = DarkForestOutline,
    outlineVariant = DarkForestOutlineVariant,
    error = CoralErrorDark,
    onError = CoralOnErrorDark,
    errorContainer = CoralErrorContainerDark,
    onErrorContainer = CoralOnErrorContainerDark
)

val MaqadiShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MaqadiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalMaqadiColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = MaqadiTypography,
            shapes = MaqadiShapes,
            content = content
        )
    }
}

object MaqadiThemeExtras {
    val colors: MaqadiExtendedColors
        @Composable
        get() = LocalMaqadiColors.current
}
