package com.example.myfirstbank.feature.profile

import androidx.compose.runtime.Composable
import com.example.myfirstbank.core.navigation.ScreenIds
import com.example.myfirstbank.engine.sdui.ComponentRenderer
import com.example.myfirstbank.engine.sdui.SDUIAction
import com.example.myfirstbank.engine.sdui.SDUIScreen

object ProfileFeatureEntry {
    const val SCREEN_ID: String = ScreenIds.PROFILE
}

@Composable
fun ProfileSduiHost(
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
