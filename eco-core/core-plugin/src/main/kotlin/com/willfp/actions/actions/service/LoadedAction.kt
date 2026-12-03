package com.willfp.actions.actions.service

import com.willfp.actions.api.action.Action
import wiki.ecohub.rules.holder.Holder

class LoadedAction(
    override val id: String,
    override val isEnabled: Boolean,
    val holder: Holder
) : Action
