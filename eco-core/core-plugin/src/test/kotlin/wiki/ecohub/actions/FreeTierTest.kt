package wiki.ecohub.actions

import wiki.ecohub.actions.actions.model.FreeTier
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class FreeTierTest {
    @Test
    fun `free allows first five`() {
        val freeTier = FreeTier(isFree = true)

        assertTrue((0 until FreeTier.MAX_ACTIONS).all { freeTier.allows(it) })
    }

    @Test
    fun `free rejects sixth`() {
        assertFalse(FreeTier(isFree = true).allows(FreeTier.MAX_ACTIONS))
    }

    @Test
    fun `premium has no limit`() {
        assertTrue(FreeTier(isFree = false).allows(1000))
    }
}
