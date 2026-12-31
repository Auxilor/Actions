package wiki.ecohub.actions

import wiki.ecohub.actions.actions.integration.ActionLoader
import wiki.ecohub.actions.actions.integration.ActionPlaceholders
import wiki.ecohub.actions.actions.model.FreeTier
import wiki.ecohub.actions.actions.service.ActionService
import wiki.ecohub.actions.api.ActionsApi
import wiki.ecohub.actions.api.action.ActionsManager
import wiki.ecohub.actions.commands.actionsCommand
import wiki.ecohub.actions.core.error.LoadReport
import wiki.ecohub.actions.core.placeholders.PlaceholderRegistrar
import wiki.ecohub.actions.core.registry.ConfigDrivenRegistry
import org.bukkit.plugin.ServicePriority
import wiki.ecohub.config.category.NativeConfigCategory
import wiki.ecohub.core.command.EcoCommand
import wiki.ecohub.core.plugin.EcoPlugin
import wiki.ecohub.provider.metrics.EcoMetricsChart
import wiki.ecohub.rules.holder.registerGenericHolderProvider

class ActionsPlugin : EcoPlugin() {
    private val report = LoadReport().apply { quiet = true }
    private val placeholderRegistrar = PlaceholderRegistrar(this)

    private val actionLoader = ActionLoader(this, FreeTier(BuildConfig.FREE_VERSION))

    private val actions = ConfigDrivenRegistry(
        id = "action",
        directory = "actions",
        displayName = "actions",
        loader = actionLoader,
        report = report,
        onBeforeReload = { actionLoader.reset() }
    )

    private val actionService = ActionService(actions)

    private val api = object : ActionsApi {
        override val actions: ActionsManager = actionService
    }

    override fun loadConfigCategories(): List<NativeConfigCategory> = listOf(actions)

    override fun handleEnable() {
        registerGenericHolderProvider { actionService.holders() }
        server.servicesManager.register(ActionsApi::class.java, api, this, ServicePriority.Normal)
    }

    override fun handleReload() {
        placeholderRegistrar.registerAll(listOf(ActionPlaceholders(actionService)))

        if (!report.quiet) {
            logger.info(report.summary())
        }
        report.reset()
    }

    override fun handleAfterLoad() {
        report.quiet = false
    }

    override fun loadPluginCommands(): List<EcoCommand> = listOf(actionsCommand(actionService))

    override fun getCustomCharts() = listOf(
        EcoMetricsChart.SingleLine("total_actions") { actionService.getActions().size },
        EcoMetricsChart.SingleLine("enabled_actions") { actionService.getActions().count { it.isEnabled } },
        toggleChart(id = "cooldown_message_enabled", path = "cooldown.message-enabled"),
        toggleChart(id = "cooldown_actionbar", path = "cooldown.in-actionbar"),
        toggleChart(id = "cooldown_sound", path = "cooldown.sound"),
        toggleChart(id = "telekinesis_on_players", path = "effects.telekinesis.on-players"),
        toggleChart(id = "use_setblock_break", path = "effects.use-setblock-break"),
        EcoMetricsChart.SimplePie("plugin_version") {
            if (BuildConfig.FREE_VERSION) "Free" else "Premium"
        }
    )

    private fun toggleChart(id: String, path: String) = EcoMetricsChart.SimplePie(id) {
        if (configYml.getBool(path)) "enabled" else "disabled"
    }
}
