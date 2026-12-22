package wiki.ecohub.actions.actions.model

class FreeTier(private val isFree: Boolean) {
    fun allows(loadedCount: Int): Boolean = !isFree || loadedCount < MAX_ACTIONS

    companion object {
        const val MAX_ACTIONS = 5
    }
}
