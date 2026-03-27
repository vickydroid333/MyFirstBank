package com.example.myfirstbank.feature.accounts

import androidx.compose.runtime.Composable
import com.example.myfirstbank.core.navigation.ScreenIds
import com.example.myfirstbank.engine.sdui.ComponentRenderer
import com.example.myfirstbank.engine.sdui.SDUIAction
import com.example.myfirstbank.engine.sdui.SDUIScreen

object AccountsFeatureEntry {
    const val SCREEN_ID: String = ScreenIds.ACCOUNTS
}

@Composable
fun AccountsSduiHost(
    screen: SDUIScreen,
    formData: Map<String, String>,
    onAction: (SDUIAction) -> Unit,
    onFieldChanged: (String, String) -> Unit
) {
    ComponentRenderer(
        components = screen.components,
        onAction = onAction,
        formData = formData,
        onFieldChanged = onFieldChanged
    )
}
