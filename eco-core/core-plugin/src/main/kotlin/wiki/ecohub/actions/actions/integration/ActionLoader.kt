package wiki.ecohub.actions.actions.integration

import wiki.ecohub.actions.actions.model.FreeTier
import wiki.ecohub.actions.actions.service.LoadedAction
import wiki.ecohub.actions.core.error.LoadContext
import wiki.ecohub.actions.core.registry.ConfigLoader
import wiki.ecohub.config.Config
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.rules.condition.Conditions
import wiki.ecohub.rules.effect.Effects
import wiki.ecohub.rules.holder.SimpleHolder
import java.util.concurrent.atomic.AtomicInteger

class ActionLoader(
    private val plugin: EcoPlugin,
    private val freeTier: FreeTier
) : ConfigLoader<LoadedAction> {
    private val loadedCount = AtomicInteger(0)

    fun reset() {
        loadedCount.set(0)
    }

    override fun load(id: String, config: Config, context: LoadContext): LoadedAction? {
        if (!freeTier.allows(loadedCount.get())) {
            plugin.logger.warning("The free version of Actions only supports ${FreeTier.MAX_ACTIONS} actions.")
            plugin.logger.warning("Purchase the full version of Actions to remove this restriction!")
            return context.skip()
        }

        loadedCount.incrementAndGet()

        return LoadedAction(
            id,
            config.getBool("enabled"),
            SimpleHolder(
                plugin.createNamespacedKey(id),
                Effects.compile(config.getSubsections("effects"), context.violationContext),
                Conditions.compile(config.getSubsections("conditions"), context.violationContext)
            )
        )
    }
}
