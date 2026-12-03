package com.willfp.actions.api

import com.willfp.actions.api.action.ActionsManager
import org.bukkit.Bukkit

interface ActionsApi {
    val actions: ActionsManager

    companion object {
        @JvmStatic
        fun get(): ActionsApi =
            Bukkit.getServicesManager().load(ActionsApi::class.java) ?: error("Actions is not enabled")
    }
}
