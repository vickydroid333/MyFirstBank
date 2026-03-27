package com.example.myfirstbank.feature.payments

import androidx.compose.runtime.Composable
import com.example.myfirstbank.core.navigation.ScreenIds
import com.example.myfirstbank.engine.sdui.ComponentRenderer
import com.example.myfirstbank.engine.sdui.SDUIAction
import com.example.myfirstbank.engine.sdui.SDUIScreen

object PaymentsFeatureEntry {
    const val SCREEN_ID: String = ScreenIds.PAYMENTS
    const val ADD_BENEFICIARY_SCREEN_ID: String = ScreenIds.ADD_BENEFICIARY
}

@Composable
fun PaymentsSduiHost(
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
