package com.example.myfirstbank

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.example.myfirstbank.engine.sdui.SDUIAction
import com.example.myfirstbank.engine.sdui.SDUIScreen
import com.example.myfirstbank.feature.accounts.AccountsFeatureEntry
import com.example.myfirstbank.feature.accounts.AccountsSduiHost
import com.example.myfirstbank.feature.auth.AuthFeatureEntry
import com.example.myfirstbank.feature.auth.AuthSduiHost
import com.example.myfirstbank.feature.home.HomeFeatureEntry
import com.example.myfirstbank.feature.home.HomeSduiHost
import com.example.myfirstbank.feature.payments.PaymentsFeatureEntry
import com.example.myfirstbank.feature.payments.PaymentsSduiHost
import com.example.myfirstbank.feature.profile.ProfileFeatureEntry
import com.example.myfirstbank.feature.profile.ProfileSduiHost

private typealias ScreenHost = @Composable (
    screen: SDUIScreen,
    formData: Map<String, String>,
    onAction: (SDUIAction) -> Unit,
    onFieldChanged: (String, String) -> Unit
) -> Unit

class FeatureScreenRouter(
    private val routes: Map<String, ScreenHost>
) {
    @Composable
    fun Render(
        screen: SDUIScreen,
        formData: Map<String, String>,
        onAction: (SDUIAction) -> Unit,
        onFieldChanged: (String, String) -> Unit,
        unsupportedModifier: Modifier
    ) {
        val host = routes[screen.id]
        if (host != null) {
            host(screen, formData, onAction, onFieldChanged)
        } else {
            Text(
                text = "Unsupported screen: ${screen.id}",
                color = MaterialTheme.colorScheme.error,
                modifier = unsupportedModifier
            )
        }
    }

    companion object {
        fun default(): FeatureScreenRouter {
            return FeatureScreenRouter(
                routes = mapOf(
                    AuthFeatureEntry.SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        AuthSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    },
                    HomeFeatureEntry.SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        HomeSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    },
                    PaymentsFeatureEntry.SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        PaymentsSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    },
                    PaymentsFeatureEntry.ADD_BENEFICIARY_SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        PaymentsSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    },
                    AccountsFeatureEntry.SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        AccountsSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    },
                    ProfileFeatureEntry.SCREEN_ID to { screen, formData, onAction, onFieldChanged ->
                        ProfileSduiHost(
                            screen = screen,
                            formData = formData,
                            onAction = onAction,
                            onFieldChanged = onFieldChanged
                        )
                    }
                )
            )
        }
    }
}

