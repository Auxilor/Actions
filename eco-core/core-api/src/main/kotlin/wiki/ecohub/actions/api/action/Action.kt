package wiki.ecohub.actions.api.action

/** An action, loaded from a file in the `actions` folder. */
interface Action {
    /** The ID, taken from the file name. */
    val id: String

    /**
     * Whether the action is enabled, from `enabled` in its config.
     * A disabled action has no effects and is never met.
     */
    val isEnabled: Boolean
}
