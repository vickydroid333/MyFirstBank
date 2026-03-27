package com.example.myfirstbank.engine.sdui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SDUIReducerTest {

    @Test
    fun `set loading resets form and starts loading state`() {
        val initial = SDUIState(
            isLoading = false,
            error = "old",
            formData = mapOf("k" to "v")
        )

        val reduced = SDUIReducer.reduce(initial, SDUIIntent.SetLoading("home"))

        assertTrue(reduced.isLoading)
        assertEquals(null, reduced.error)
        assertTrue(reduced.formData.isEmpty())
    }

    @Test
    fun `update field stores immutable key value`() {
        val initial = SDUIState(formData = mapOf("a" to "1"))

        val reduced = SDUIReducer.reduce(initial, SDUIIntent.UpdateField("b", "2"))

        assertEquals("1", reduced.formData["a"])
        assertEquals("2", reduced.formData["b"])
    }

    @Test
    fun `screen loaded stops loading and sets screen`() {
        val loadedScreen = SDUIScreen(id = "home", components = emptyList())
        val initial = SDUIState(isLoading = true)

        val reduced = SDUIReducer.reduce(initial, SDUIIntent.ScreenLoaded(loadedScreen))

        assertFalse(reduced.isLoading)
        assertEquals("home", reduced.screen?.id)
        assertEquals(null, reduced.error)
    }
}
