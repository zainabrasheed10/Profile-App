package com.example.jetpackapplication

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

@Composable
fun NavigationStack() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { BottomNavigationBar(navController = navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Main.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Screen.Main.route) {
                MainScreen(navController = navController)
            }

            composable(
                route = Screen.Detail.route + "?text={text}",
                arguments = listOf(
                    navArgument("text") {
                        type = NavType.StringType
                        nullable = true
                    }
                )
            ) {
                val textArg = it.arguments?.getString("text")
                DetailScreen()
            }

            composable(route = Screen.Profile.route) {
                ProfileScreen()
            }

            composable(route = Screen.Settings.route) {
                SettingsScreen(navController = navController)
            }
        }
    }
}
