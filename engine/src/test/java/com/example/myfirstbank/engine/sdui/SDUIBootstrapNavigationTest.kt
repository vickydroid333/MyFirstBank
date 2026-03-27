package com.example.myfirstbank.engine.sdui

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SDUIBootstrapNavigationTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `initial screen is loaded through repository bootstrap`() {
        runTest {
            val viewModel = SDUIViewModel(repository = MockScreenRepository())

            viewModel.processIntent(SDUIIntent.LoadInitialScreen)
            advanceUntilIdle()

            assertEquals("login", viewModel.uiState.value.screen?.id)
        }
    }
}
