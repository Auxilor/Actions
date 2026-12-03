package com.willfp.actions

import com.willfp.actions.actions.integration.ActionLoader
import com.willfp.actions.actions.integration.ActionPlaceholders
import com.willfp.actions.actions.model.FreeTier
import com.willfp.actions.actions.service.ActionService
import com.willfp.actions.api.ActionsApi
import com.willfp.actions.api.action.ActionsManager
import com.willfp.actions.commands.actionsCommand
import com.willfp.actions.core.error.LoadReport
import com.willfp.actions.core.placeholders.PlaceholderRegistrar
import com.willfp.actions.core.registry.ConfigDrivenRegistry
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
        EcoMetricsChart.SimplePie("cooldown_message_enabled") {
            if (configYml.getBool("cooldown.message-enabled")) "enabled" else "disabled"
        },
        EcoMetricsChart.SimplePie("cooldown_actionbar") {
            if (configYml.getBool("cooldown.in-actionbar")) "enabled" else "disabled"
        },
        EcoMetricsChart.SimplePie("cooldown_sound") {
            if (configYml.getBool("cooldown.sound")) "enabled" else "disabled"
        },
        EcoMetricsChart.SimplePie("telekinesis_on_players") {
            if (configYml.getBool("effects.telekinesis.on-players")) "enabled" else "disabled"
        },
        EcoMetricsChart.SimplePie("use_setblock_break") {
            if (configYml.getBool("effects.use-setblock-break")) "enabled" else "disabled"
        },
        EcoMetricsChart.SimplePie("plugin_version") {
            if (BuildConfig.FREE_VERSION) "Free" else "Premium"
        }
    )
}
