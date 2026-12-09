package com.example.pr5_1_panarin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pr5_1_panarin.ui.screens.DetailScreen
import com.example.pr5_1_panarin.ui.screens.ListScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ListScreen(
                navController = navController,
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )
        }
        composable(
            route = "detail/{specialtyId}",
            arguments = listOf(
                navArgument("specialtyId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val specialtyId = backStackEntry.arguments?.getInt("specialtyId") ?: 1
            DetailScreen(
                specialtyId = specialtyId,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
