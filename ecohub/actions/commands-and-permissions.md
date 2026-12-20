---
title: "Commands and Permissions"
sidebar_position: 3
---

Actions ships a single base command, `/actions`, with a subcommand for reloading your configs. Every command has its own permission, listed below. All permissions default to operators.

| Command | Description | Permission |
| --- | --- | --- |
| `/actions` | Base command, needed to run any subcommand. | `actions.command.actions` |
| `/actions reload` | Reload the plugin and all action configs. | `actions.command.reload` |

`actions.command.*` grants every command permission, and `actions.*` grants every Actions permission.

:::info Sharing configs through lrcdb
Importing and exporting configs on [lrcdb](https://lrcdb.auxilor.io/) is done with libreforge's `/lrcdb` command, not `/actions`: `/lrcdb import <id>` and `/lrcdb export <plugin> <category> <id>`, both under the `libreforge.command.lrcdb` permission.
:::

:::tip Reload after every edit
Changes to `config.yml` or any file in `/actions/` only take effect once you run `/actions reload`. The confirmation message reports the reload time and how many actions loaded.
:::

<hr/>

## Where to go next

- **Build an action to reload:** [How to Make a Custom Action](how-to-make-a-custom-action).
- **Plugin settings:** [Plugin Config](plugin-config).
- **Share configs:** browse community actions on [lrcdb](https://lrcdb.auxilor.io/), and share yours with `/lrcdb export`.