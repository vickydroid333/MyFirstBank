package com.example.myfirstbank.feature.auth

import androidx.compose.runtime.Composable
import com.example.myfirstbank.core.navigation.ScreenIds
import com.example.myfirstbank.engine.sdui.ComponentRenderer
import com.example.myfirstbank.engine.sdui.SDUIAction
import com.example.myfirstbank.engine.sdui.SDUIScreen

object AuthFeatureEntry {
    const val SCREEN_ID: String = ScreenIds.LOGIN
}

@Composable
fun AuthSduiHost(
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
