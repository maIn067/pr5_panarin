package com.example.pr5_panarin.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class MarketplaceColors {
    companion object {
        val LightPrimary = Color(0xFF111111)
        val LightOnPrimary = Color(0xFFFFFFFF)
        val LightPrimaryContainer = Color(0xFFFFFFFF)
        val LightOnPrimaryContainer = Color(0xFF111111)
        val LightBackground = Color(0xFFFFFFFF)
        val LightOnBackground = Color(0xFF111111)
        val LightSurface = Color(0xFFFFFFFF)
        val LightOnSurface = Color(0xFF111111)
        val LightSurfaceVariant = Color(0xFFF5F5F5)
        val LightOnSurfaceVariant = Color(0xFF555555)
        val LightOutline = Color(0xFFD0D0D0)

        val DarkPrimary = Color(0xFFEEEEEE)
        val DarkOnPrimary = Color(0xFF121212)
        val DarkPrimaryContainer = Color(0xFF1A1A1A)
        val DarkOnPrimaryContainer = Color(0xFFEEEEEE)
        val DarkBackground = Color(0xFF121212)
        val DarkOnBackground = Color(0xFFEEEEEE)
        val DarkSurface = Color(0xFF1A1A1A)
        val DarkOnSurface = Color(0xFFEEEEEE)
        val DarkSurfaceVariant = Color(0xFF242424)
        val DarkOnSurfaceVariant = Color(0xFFB0B0B0)
        val DarkOutline = Color(0xFF3A3A3A)
    }
}

private val LightColorPalette = lightColorScheme(
    primary = MarketplaceColors.LightPrimary,
    onPrimary = MarketplaceColors.LightOnPrimary,
    primaryContainer = MarketplaceColors.LightPrimaryContainer,
    onPrimaryContainer = MarketplaceColors.LightOnPrimaryContainer,
    background = MarketplaceColors.LightBackground,
    onBackground = MarketplaceColors.LightOnBackground,
    surface = MarketplaceColors.LightSurface,
    onSurface = MarketplaceColors.LightOnSurface,
    surfaceVariant = MarketplaceColors.LightSurfaceVariant,
    onSurfaceVariant = MarketplaceColors.LightOnSurfaceVariant,
    outline = MarketplaceColors.LightOutline
)

private val DarkColorPalette = darkColorScheme(
    primary = MarketplaceColors.DarkPrimary,
    onPrimary = MarketplaceColors.DarkOnPrimary,
    primaryContainer = MarketplaceColors.DarkPrimaryContainer,
    onPrimaryContainer = MarketplaceColors.DarkOnPrimaryContainer,
    background = MarketplaceColors.DarkBackground,
    onBackground = MarketplaceColors.DarkOnBackground,
    surface = MarketplaceColors.DarkSurface,
    onSurface = MarketplaceColors.DarkOnSurface,
    surfaceVariant = MarketplaceColors.DarkSurfaceVariant,
    onSurfaceVariant = MarketplaceColors.DarkOnSurfaceVariant,
    outline = MarketplaceColors.DarkOutline
)

private val MarketplaceTypography = Typography(
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)

@Composable
fun MarketplaceTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colorScheme = colors,
        typography = MarketplaceTypography,
        content = content
    )
}
