package wiki.ecohub.actions.actions.service

import wiki.ecohub.actions.api.action.Action
import wiki.ecohub.rules.holder.Holder

class LoadedAction(
    override val id: String,
    override val isEnabled: Boolean,
    val holder: Holder
) : Action
