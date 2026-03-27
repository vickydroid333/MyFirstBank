package com.example.myfirstbank.engine.sdui

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SDUINavigationHandlingTest {

	@get:Rule
	val mainDispatcherRule = MainDispatcherRule()

	@Test
	fun `navigate action loads destination screen`() {
		runTest {
			val viewModel = SDUIViewModel(repository = MockScreenRepository())

			viewModel.processIntent(SDUIIntent.LoadScreen("home"))
			advanceUntilIdle()
			assertEquals("home", viewModel.uiState.value.screen?.id)

			viewModel.processIntent(SDUIIntent.HandleAction(SDUIAction.Navigate("payments")))
			advanceUntilIdle()

			assertEquals("payments", viewModel.uiState.value.screen?.id)
		}
	}
}


