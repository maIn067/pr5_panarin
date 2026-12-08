package com.example.pr5_panarin

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.rememberNavController
import com.example.pr5_panarin.ui.navigation.AppNavHost
import com.example.pr5_panarin.ui.theme.MarketplaceTheme

private const val THEME_PREFS = "marketplace_theme_prefs"
private const val KEY_DARK_THEME = "is_dark_theme"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(THEME_PREFS, Context.MODE_PRIVATE)
        val initialDark = prefs.getBoolean(KEY_DARK_THEME, false)

        setContent {
            MarketplaceApp(
                initialDarkTheme = initialDark,
                onThemeChanged = { dark ->
                    prefs.edit().putBoolean(KEY_DARK_THEME, dark).apply()
                    applySystemBarStyle(dark)
                }
            )
        }
    }

    private fun applySystemBarStyle(darkTheme: Boolean) {
        val style = if (darkTheme) {
            SystemBarStyle.dark(Color.TRANSPARENT)
        } else {
            SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        }
        enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
    }
}

@Composable
fun MarketplaceApp(
    initialDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit
) {
    var isDarkTheme by rememberSaveable { mutableStateOf(initialDarkTheme) }
    val navController = rememberNavController()

    SideEffect {
        onThemeChanged(isDarkTheme)
    }

    MarketplaceTheme(darkTheme = isDarkTheme) {
        AppNavHost(
            navController = navController,
            isDarkTheme = isDarkTheme,
            onToggleTheme = {
                isDarkTheme = !isDarkTheme
            }
        )
    }
}
