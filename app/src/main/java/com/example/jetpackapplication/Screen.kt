package com.example.jetpackapplication

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String){
    object Main: Screen("main_screen")
    object Detail: Screen("detail_screen")
    object Profile: Screen("profile_screen")
    object Settings: Screen("settings_screen")
}

sealed class SettingItem {
    data class SwitchSetting(
        val title: String,
        val description: String? = null,
        val initialValue: Boolean
    ) : SettingItem()

    data class ClickableSetting(
        val title: String,
        val description: String? = null,
        val onClick: () -> Unit
    ) : SettingItem()

    data class CategoryHeader(
        val title: String
    ) : SettingItem()
}

data class NavigationItem(
    val title: String,
    val icon: ImageVector,
    val route: String
)

val navigationItems = listOf(
    NavigationItem(
        title = "Home",
        icon = Icons.Default.Home,
        route = Screen.Main.route
    ),
    NavigationItem(
        title = "Profile",
        icon = Icons.Default.Person,
        route = Screen.Profile.route
    ),
    NavigationItem(
        title = "Details",
        icon = Icons.Default.Info,
        route = Screen.Detail.route
    ),
    NavigationItem(
        title = "Settings",
        icon = Icons.Default.Settings,
        route = Screen.Settings.route
    )
)