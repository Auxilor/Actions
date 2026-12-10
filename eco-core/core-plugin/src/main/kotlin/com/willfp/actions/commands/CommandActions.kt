package com.willfp.actions.commands

import com.willfp.actions.actions.service.ActionService
import wiki.ecohub.core.command.command
import wiki.ecohub.core.command.reloadSubcommand
import wiki.ecohub.core.plugin.EcoPlugin

internal fun EcoPlugin.actionsCommand(actions: ActionService) =
    command(name = "actions", permission = "actions.command.actions") {
        reloadSubcommand(
            "actions.command.reload",
            "count" to { actions.getActions().size }
        )
    }
