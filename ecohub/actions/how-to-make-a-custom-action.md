---
title: "How to Make a Custom Action"
sidebar_position: 1
---

An action is a single YAML file that runs a set of **effects** when a **trigger** fires, optionally gated by **conditions**. This page covers making one from scratch.

## Quick start

1. Open the `/actions/` folder in your plugin directory. Each `.yml` file here is one action.
2. Copy `_example.yml` to a new file, e.g. `coins_on_kill.yml`.
3. Make sure the file has `enabled: true`, then edit the `effects` and `conditions` sections to do what you want (see below).
4. Run `/actions reload` in-game or from console. The chat message confirms the reload: `Reloaded in Xms! Loaded N actions.`
5. Trigger the action in-game to confirm it works.

:::tip
`_example.yml` is included as a reference and is **never loaded**, so copy or rename it to make a real action. You can also organise actions into subfolders inside `actions/`, and they'll still load. The folder layout has no effect on behaviour.
:::

## Naming and IDs

The file name without `.yml` is the action's ID, e.g. `coins_on_kill.yml` has the ID `coins_on_kill`. The ID is what the [`%actions_<id>_is_met%` placeholder](placeholderapi) uses. The free version of Actions loads at most 5 actions.

:::warning ID rules
IDs may only contain lowercase letters, numbers, and underscores (a-z, 0-9, _). No spaces, capitals, or hyphens, or the action will not load.
:::

## The structure of an action

| Part | What it controls |
| --- | --- |
| **Enabled** | Whether the action's effects run. Required: if omitted, the action is disabled. |
| **Effects** | What the action does, when it triggers, and what it filters on. |
| **Conditions** | Requirements the player must meet for the effects to run. |

Here is the full `_example.yml`, which pays players for killing non-player entities at a rate of $0.25 per victim level:

```yaml
# === Enabled: whether the effects run ===
enabled: true # Set to false to stop the effects without deleting the file.

# === Effects: what happens, and when ===
effects:
  - id: give_money # The effect to run, from the libreforge effects list.
    args:
      amount: "0.25 * %victim_level%" # Effect arguments, where placeholders are evaluated as expressions.
    triggers:
      - kill # The event that fires this effect.
    filters:
      not_entities:
        - player # Only run for non-player victims.

# === Conditions: requirements to run at all ===
conditions: [ ] # An empty list means the action always runs when triggered.
```

### Enabled

Controls whether the action's effects run.

```yaml
enabled: true # Set to false to stop the effects without deleting the file.
```

:::warning
`enabled` defaults to `false`. A file without `enabled: true` still loads and counts in the reload message, but its effects never run and its `%actions_<id>_is_met%` placeholder always returns `0`.
:::

### Effects

The effects section is the core of the action: it defines what runs, what triggers it, and what it filters or mutates.

```yaml
effects:
  - id: give_money # The effect ID from the libreforge effects list.
    args:
      amount: "0.25 * %victim_level%" # The arguments for that effect.
    triggers:
      - kill # One or more triggers that fire the effect.
    filters:
      not_entities:
        - player # Filters that narrow when the effect runs.
```

:::danger Effects are their own system
Effects, conditions, filters, mutators, and triggers are shared libreforge systems, not unique to Actions. Read [Configuring an Effect](https://hub.auxilor.io/wiki/libreforge/configuring-an-effect) to configure this section correctly. To string several effects under one trigger, see [Configuring an Effect Chain](https://hub.auxilor.io/wiki/libreforge/configuring-a-chain).
:::

### Conditions

Conditions are requirements the player must meet for the action to run. An empty list means it always runs when triggered.

```yaml
conditions:
  - id: above_health # The condition ID from the libreforge conditions list.
    args:
      health: 10 # This action only runs while the player is above 10 health.
```

Conditions are also what the [`%actions_<id>_is_met%` placeholder](placeholderapi) reads, so you can reuse an action's conditions in other plugins like EcoShop. See [Configuring a Condition](https://hub.auxilor.io/wiki/libreforge/configuring-a-condition) for the full option set.

## Internal placeholders

Actions has no placeholders of its own inside action files. Effect arguments can use the placeholders of the trigger that fired them, such as `%victim_level%` on `kill`; see [Configuring an Effect](https://hub.auxilor.io/wiki/libreforge/configuring-an-effect).

:::tip Troubleshooting
- **Action not running?** Check the file has `enabled: true`: if the key is missing, the action is disabled. Then confirm the trigger matches the event you expect. Run `/actions reload` after every edit.
- **Only some actions load?** The free version caps you at 5 actions. The console logs a warning when the limit is hit; upgrade to the full version to remove it.
- **Reload says fewer actions than you have files?** A file failed to parse. Check the console for the YAML error and confirm the ID is lowercase letters, numbers, and underscores only.
:::

<hr/>

## Where to go next

- **Reuse conditions elsewhere:** see [PlaceholderAPI](placeholderapi).
- **Reload:** see [Commands and Permissions](commands-and-permissions).
- **Community configs:** find and share user-made actions on [lrcdb](https://lrcdb.auxilor.io/).
- **Defaults:** browse the shipped example configs [here](https://github.com/Auxilor/Actions/tree/master/eco-core/core-plugin/src/main/resources/actions).
