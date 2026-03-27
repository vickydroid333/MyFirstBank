package com.example.myfirstbank.engine.sdui

import kotlinx.serialization.decodeFromString
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SDUIJsonParsingTest {

    @Test
    fun `login payload parses top bar and multiline header`() {
        val payload = MockScreenJsonApi.screenPayloads.getValue("login")

        val parsed = SDUIJsonParser.instance.decodeFromString<SDUIScreen>(payload)

        assertEquals("1.0", parsed.metadata?.get("schemaVersion"))
        assertEquals(TopBarLeading.ICON, parsed.topBar?.leading)
        assertEquals("bank", parsed.topBar?.leadingIcon)
        assertEquals(false, parsed.topBar?.showNotifications)

        val header = parsed.components.first() as SDUIComponent.Header
        assertEquals("Secure\nPortal", header.title)
    }

    @Test
    fun `home payload parses into expected top-level structure`() {
        val payload = MockScreenJsonApi.screenPayloads.getValue("home")

        val parsed = SDUIJsonParser.instance.decodeFromString<SDUIScreen>(payload)

        assertEquals("home", parsed.id)
        assertEquals("1.0", parsed.metadata?.get("schemaVersion"))
        assertEquals(TopBarLeading.PROFILE, parsed.topBar?.leading)
        assertTrue(parsed.components.isNotEmpty())
        assertTrue(parsed.components.first() is SDUIComponent.HomeNetWorthSummary)
    }

    @Test
    fun `payments payload contains navigate action for add recipient`() {
        val payload = MockScreenJsonApi.screenPayloads.getValue("payments")
        val parsed = SDUIJsonParser.instance.decodeFromString<SDUIScreen>(payload)

        val beneficiary = parsed.components.filterIsInstance<SDUIComponent.BeneficiaryGrid>().first()
        val action = beneficiary.addNewAction as SDUIAction.Navigate

        assertEquals("add_beneficiary", action.destination)
    }
}
