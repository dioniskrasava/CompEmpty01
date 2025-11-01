package com.majo.compempty01

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.*
import com.majo.compempty01.ui.screens.MainScreenContent
import com.majo.compempty01.ui.screens.ProfileScreenContent
import com.majo.compempty01.ui.screens.SettingsScreenContent

@Composable
fun EducationalApp() {
    var currentScreen by remember { mutableStateOf("main") }
    var counter by remember { mutableIntStateOf(0) }
    var textInput by remember { mutableStateOf("") }
    var items by remember { mutableStateOf(listOf("Элемент 1", "Элемент 2", "Элемент 3")) }

    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    var isDarkTheme by rememberSaveable { mutableStateOf(false) }
    var notificationsEnabled by rememberSaveable { mutableStateOf(true) }

    when (currentScreen) {
        "main" -> MainScreenContent(
            counter = counter,
            onCounterChange = { counter = it },
            textInput = textInput,
            onTextInputChange = { textInput = it },
            items = items,
            onItemsChange = { items = it },
            onNavigateToProfile = { currentScreen = "profile" },
            onNavigateToSettings = { currentScreen = "settings" }
        )
        "profile" -> ProfileScreenContent(
            name = name,
            onNameChange = { name = it },
            email = email,
            onEmailChange = { email = it },
            password = password,
            onPasswordChange = { password = it },
            onNavigateBack = { currentScreen = "main" }
        )
        "settings" -> SettingsScreenContent(
            isDarkTheme = isDarkTheme,
            onDarkThemeChange = { isDarkTheme = it },
            notificationsEnabled = notificationsEnabled,
            onNotificationsEnabledChange = { notificationsEnabled = it },
            onNavigateBack = { currentScreen = "main" }
        )
    }
}