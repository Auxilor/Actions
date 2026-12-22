package wiki.ecohub.actions.api.action

import org.bukkit.entity.Player

/** Every loaded action. */
interface ActionsManager {
    /** Every action, enabled or not. */
    fun getActions(): Collection<Action>

    /** The action with [id], or null when there is none. */
    fun getAction(id: String): Action?

    /**
     * Whether [player] meets the conditions of the action with [id]. A disabled or
     * unknown action is never met.
     */
    fun isMet(player: Player, id: String): Boolean
}
