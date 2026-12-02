package com.willfp.actions.commands

import com.willfp.actions.ActionsPlugin
import com.willfp.actions.actions.Actions
import wiki.ecohub.core.command.command
import wiki.ecohub.core.command.reloadSubcommand

internal fun ActionsPlugin.actionsCommand() = command(name = "actions", permission = "actions.command.actions") {
    reloadSubcommand(
        "actions.command.reload",
        "count" to { Actions.values().size }
    )
}
