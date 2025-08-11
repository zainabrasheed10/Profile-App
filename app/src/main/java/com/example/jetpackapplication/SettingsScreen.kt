package com.example.jetpackapplication

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("RememberReturnType")
@Composable
fun SettingsScreen(
    navController : NavController
) {
    val settingsList = remember {
        listOf(
            SettingItem.CategoryHeader("General"),
            SettingItem.SwitchSetting("Dark Mode", initialValue = false),
            SettingItem.ClickableSetting("Language", "English", onClick = {}),
            SettingItem.CategoryHeader("Notifications"),
            SettingItem.SwitchSetting("Notifications", initialValue = true),
            SettingItem.ClickableSetting("Sound", "Off", onClick = {}),
            SettingItem.ClickableSetting("Vibrate", "Off", onClick = {}),
            SettingItem.CategoryHeader("Account"),
            SettingItem.ClickableSetting("Change Password", "null", onClick = {}),
            SettingItem.ClickableSetting("Logout", "null", onClick = {})
        ) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Settings",
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                windowInsets = WindowInsets(0, 0, 0, 0)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
        ) {
            items(settingsList) { item ->
                when (item) {
                    is SettingItem.SwitchSetting -> {
                        val checkState = remember { mutableStateOf(item.initialValue) }
                        ListItem(
                            headlineContent = { Text(item.title) },
                            supportingContent = { Text(item.description ?: "") },
                            trailingContent = {
                                Switch(
                                    checked = checkState.value,
                                    onCheckedChange = { checkState.value = it }
                                )
                            }
                        )
                        Divider(
                            modifier = Modifier.padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.outline
                        )
                    }

                    is SettingItem.ClickableSetting -> {
                        ListItem(
                            headlineContent = { Text(item.title) },
                            supportingContent = { Text(item.description ?: "") },
                            modifier = Modifier.clickable { item.onClick() }
                        )
                        Divider(
                            modifier = Modifier.padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.outline
                        )
                    }

                    is SettingItem.CategoryHeader -> {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                        Divider(
                            modifier = Modifier.padding(vertical = 4.dp),
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }
        }
    }
    /*Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Settings Screen")

        //Gesture based Animation(Drag)
        var offsetX by remember { mutableFloatStateOf(0f) }
        var offsetY by remember { mutableFloatStateOf(0f) }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, _, _ ->
                        offsetX += pan.x
                        offsetY += pan.y
                    }
                }
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                    .size(100.dp)
                    .background(Color.Gray)
            )
        }
    }*/
}