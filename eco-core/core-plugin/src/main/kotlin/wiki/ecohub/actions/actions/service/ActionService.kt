package wiki.ecohub.actions.actions.service

import wiki.ecohub.actions.api.action.ActionsManager
import wiki.ecohub.actions.core.registry.ConfigDrivenRegistry
import org.bukkit.entity.Player
import wiki.ecohub.rules.holder.EntityDispatcher
import wiki.ecohub.rules.holder.ProvidedHolder
import wiki.ecohub.rules.holder.SimpleProvidedHolder

class ActionService(
    private val actions: ConfigDrivenRegistry<LoadedAction>
) : ActionsManager {
    override fun getActions(): Collection<LoadedAction> = actions.all()

    override fun getAction(id: String): LoadedAction? = actions.find(id)

    fun holders(): Collection<ProvidedHolder> =
        actions.all()
            .filter { it.isEnabled }
            .map { SimpleProvidedHolder(it.holder) }

    override fun isMet(player: Player, id: String): Boolean {
        val action = getAction(id) ?: return false

        return action.isEnabled &&
            action.holder.conditions.areMet(EntityDispatcher(player), SimpleProvidedHolder(action.holder))
    }
}
