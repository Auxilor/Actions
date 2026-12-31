package wiki.ecohub.actions.api

import wiki.ecohub.actions.api.action.ActionsManager
import org.bukkit.Bukkit

/** The Actions API, registered with Bukkit's services manager while Actions is enabled. */
interface ActionsApi {
    /** Every action, and whether players meet their conditions. */
    val actions: ActionsManager

    /** Looks up the registered API. */
    companion object {
        /**
         * Gets the API from Bukkit's services manager.
         *
         * @return The API.
         * @throws IllegalStateException When Actions is not enabled.
         */
        @JvmStatic
        fun get(): ActionsApi =
            Bukkit.getServicesManager().load(ActionsApi::class.java) ?: error("Actions is not enabled")
    }
}
