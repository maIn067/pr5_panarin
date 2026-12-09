package com.example.pr5_1_panarin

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
import com.example.pr5_1_panarin.ui.navigation.AppNavGraph
import com.example.pr5_1_panarin.ui.theme.CatalogTheme

private const val PREFS_NAME = "specialty_theme_prefs"
private const val KEY_DARK_MODE = "dark_mode_enabled"

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val savedDark = prefs.getBoolean(KEY_DARK_MODE, false)

        setContent {
            SpecialtyCatalogApp(
                initialDarkTheme = savedDark,
                onThemeUpdated = { dark ->
                    prefs.edit().putBoolean(KEY_DARK_MODE, dark).apply()
                    applyBarColors(dark)
                }
            )
        }
    }

    private fun applyBarColors(darkTheme: Boolean) {
        val barStyle = if (darkTheme) {
            SystemBarStyle.dark(Color.TRANSPARENT)
        } else {
            SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        }
        enableEdgeToEdge(
            statusBarStyle = barStyle,
            navigationBarStyle = barStyle
        )
    }
}

@Composable
fun SpecialtyCatalogApp(
    initialDarkTheme: Boolean,
    onThemeUpdated: (Boolean) -> Unit
) {
    var isDarkTheme by rememberSaveable { mutableStateOf(initialDarkTheme) }
    val navController = rememberNavController()

    SideEffect {
        onThemeUpdated(isDarkTheme)
    }

    CatalogTheme(darkTheme = isDarkTheme) {
        AppNavGraph(
            navController = navController,
            isDarkTheme = isDarkTheme,
            onToggleTheme = {
                isDarkTheme = !isDarkTheme
            }
        )
    }
}
