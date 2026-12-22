package wiki.ecohub.actions

import wiki.ecohub.actions.actions.service.ActionService
import wiki.ecohub.actions.actions.service.LoadedAction
import wiki.ecohub.actions.core.registry.ConfigDrivenRegistry
import io.mockk.every
import io.mockk.mockk
import org.bukkit.entity.Player
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import wiki.ecohub.rules.holder.Holder

class ActionServiceTest {
    private val player = mockk<Player>(relaxed = true)

    private fun action(id: String, isEnabled: Boolean, conditionsMet: Boolean): LoadedAction {
        val holder = mockk<Holder>(relaxed = true)
        every { holder.conditions.areMet(any(), any()) } returns conditionsMet
        return LoadedAction(id, isEnabled, holder)
    }

    private fun service(vararg actions: LoadedAction): ActionService {
        val registry = mockk<ConfigDrivenRegistry<LoadedAction>>()
        every { registry.all() } returns actions.toList()
        every { registry.find(any()) } answers { actions.firstOrNull { action -> action.id == firstArg<String?>() } }
        return ActionService(registry)
    }

    @Test
    fun `unknown action is not met`() {
        assertFalse(service().isMet(player, "missing"))
    }

    @Test
    fun `disabled action is not met`() {
        assertFalse(service(action("jump", isEnabled = false, conditionsMet = true)).isMet(player, "jump"))
    }

    @Test
    fun `enabled action follows conds`() {
        val service = service(
            action("jump", isEnabled = true, conditionsMet = true),
            action("dash", isEnabled = true, conditionsMet = false)
        )

        assertTrue(service.isMet(player, "jump"))
        assertFalse(service.isMet(player, "dash"))
    }

    @Test
    fun `holders skip disabled`() {
        val service = service(
            action("jump", isEnabled = true, conditionsMet = true),
            action("dash", isEnabled = false, conditionsMet = true)
        )

        assertEquals(1, service.holders().size)
    }
}
