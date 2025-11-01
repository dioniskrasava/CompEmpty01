package com.majo.compempty01.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.majo.compempty01.ui.components.MainScreenScaffold

@Composable
fun MainScreenContent(
    counter: Int,
    onCounterChange: (Int) -> Unit,
    textInput: String,
    onTextInputChange: (String) -> Unit,
    items: List<String>,
    onItemsChange: (List<String>) -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    MainScreenScaffold(
        counter = counter,
        onCounterChange = onCounterChange,
        textInput = textInput,
        onTextInputChange = onTextInputChange,
        items = items,
        onItemsChange = onItemsChange,
        onNavigateToProfile = onNavigateToProfile,
        onNavigateToSettings = onNavigateToSettings,
        modifier = modifier
    )
}