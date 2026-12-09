package com.example.pr5_1_panarin.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

class CatalogColors {
    companion object {
        val LightPrimary = Color(0xFF111111)
        val LightOnPrimary = Color(0xFFFFFFFF)
        val LightBackground = Color(0xFFFFFFFF)
        val LightOnBackground = Color(0xFF111111)
        val LightSurface = Color(0xFFFFFFFF)
        val LightOnSurface = Color(0xFF111111)
        val LightOnSurfaceVariant = Color(0xFF555555)
        val LightOutline = Color(0xFFD0D0D0)

        val DarkPrimary = Color(0xFFEEEEEE)
        val DarkOnPrimary = Color(0xFF121212)
        val DarkBackground = Color(0xFF121212)
        val DarkOnBackground = Color(0xFFEEEEEE)
        val DarkSurface = Color(0xFF1A1A1A)
        val DarkOnSurface = Color(0xFFEEEEEE)
        val DarkOnSurfaceVariant = Color(0xFFB0B0B0)
        val DarkOutline = Color(0xFF3A3A3A)
    }
}

private val LightCatalogScheme = lightColorScheme(
    primary = CatalogColors.LightPrimary,
    onPrimary = CatalogColors.LightOnPrimary,
    background = CatalogColors.LightBackground,
    onBackground = CatalogColors.LightOnBackground,
    surface = CatalogColors.LightSurface,
    onSurface = CatalogColors.LightOnSurface,
    onSurfaceVariant = CatalogColors.LightOnSurfaceVariant,
    outline = CatalogColors.LightOutline
)

private val DarkCatalogScheme = darkColorScheme(
    primary = CatalogColors.DarkPrimary,
    onPrimary = CatalogColors.DarkOnPrimary,
    background = CatalogColors.DarkBackground,
    onBackground = CatalogColors.DarkOnBackground,
    surface = CatalogColors.DarkSurface,
    onSurface = CatalogColors.DarkOnSurface,
    onSurfaceVariant = CatalogColors.DarkOnSurfaceVariant,
    outline = CatalogColors.DarkOutline
)

private val CatalogTypography = Typography(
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
fun CatalogTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val scheme = if (darkTheme) {
        DarkCatalogScheme
    } else {
        LightCatalogScheme
    }

    MaterialTheme(
        colorScheme = scheme,
        typography = CatalogTypography,
        content = content
    )
}
