package wiki.ecohub.actions.actions.integration

import wiki.ecohub.actions.actions.service.ActionService
import wiki.ecohub.actions.core.placeholders.PlaceholderSource
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.ui.placeholder.Placeholder
import wiki.ecohub.ui.placeholder.type.PlayerPlaceholder

class ActionPlaceholders(
    private val actions: ActionService
) : PlaceholderSource {
    override fun externalPlaceholders(plugin: EcoPlugin): List<Placeholder> =
        actions.getActions().map { action ->
            PlayerPlaceholder(plugin, "${action.id}_is_met") { player ->
                if (actions.isMet(player, action.id)) "1" else "0"
            }
        }
}
