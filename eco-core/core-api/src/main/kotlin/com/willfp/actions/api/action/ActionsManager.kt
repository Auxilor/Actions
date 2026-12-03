package com.willfp.actions.api.action

import org.bukkit.entity.Player

interface ActionsManager {
    fun getActions(): Collection<Action>

    fun getAction(id: String): Action?

    /**
     * Whether [player] meets the conditions of the action with [id]. A disabled or
     * unknown action is never met.
     */
    fun isMet(player: Player, id: String): Boolean
}
