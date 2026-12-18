package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = AmberOchre,
    onPrimary = Color(0xFF1B1306),
    primaryContainer = AmberDim,
    onPrimaryContainer = AmberGlow,
    secondary = MossSage,
    onSecondary = Color(0xFF0A1D13),
    secondaryContainer = MossContainerDark,
    onSecondaryContainer = Color(0xFFA8D4BC),
    tertiary = EmberCrimson,
    onTertiary = Color(0xFF2B0A06),
    tertiaryContainer = EmberContainerDark,
    onTertiaryContainer = Color(0xFFF3B1A7),
    background = ObsidianBg,
    onBackground = ParchmentText,
    surface = BasaltSurface,
    onSurface = ParchmentText,
    surfaceVariant = SlateCard,
    onSurfaceVariant = MistGreyText,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = BasaltSurface,
    surfaceContainer = SlateCard,
    surfaceContainerHigh = SlateCardHigh,
    outline = HairlineDark,
    outlineVariant = Color(0xFF232730)
)

private val LightColorScheme = lightColorScheme(
    primary = OchreInk,
    onPrimary = Color(0xFFFFFBF4),
    primaryContainer = OchreLightContainer,
    onPrimaryContainer = Color(0xFF472B04),
    secondary = ForestInk,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = ForestLightContainer,
    onSecondaryContainer = Color(0xFF0E3422),
    tertiary = RustInk,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = RustLightContainer,
    onTertiaryContainer = Color(0xFF4E140E),
    background = PaperBg,
    onBackground = CharcoalInk,
    surface = PaperSurface,
    onSurface = CharcoalInk,
    surfaceVariant = PaperCard,
    onSurfaceVariant = SepiaGrey,
    surfaceContainerLowest = PaperCard,
    surfaceContainerLow = PaperBg,
    surfaceContainer = PaperSurface,
    surfaceContainerHigh = PaperCardHigh,
    outline = HairlineLight,
    outlineVariant = Color(0xFFE0D7C5)
)

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NhanChungLangTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
