<div align="center">

# Actions

**Automate your server with effects, triggers and conditions, all from config files.**

[![Version](https://img.shields.io/github/v/tag/Auxilor/Actions?sort=semver&style=for-the-badge&label=version&color=2ea44f)](https://ecohub.wiki/resources/actions)
[![Build](https://img.shields.io/github/actions/workflow/status/Auxilor/Actions/build.yml?branch=master&style=for-the-badge&label=build)](https://github.com/Auxilor/Actions/actions/workflows/build.yml)
[![Servers](https://img.shields.io/bstats/servers/16436?style=for-the-badge&color=informational)](https://bstats.org/plugin/bukkit/Actions/16436)
[![Players](https://img.shields.io/bstats/players/16436?style=for-the-badge&color=informational)](https://bstats.org/plugin/bukkit/Actions/16436)
[![Discord](https://img.shields.io/discord/452518336627081236?style=for-the-badge&label=discord&color=5865F2)](https://discord.gg/ZcwpSsE)

![Minecraft 1.21+](https://img.shields.io/badge/Minecraft-1.21+-62B47A?style=flat-square)
![Spigot, Paper and Folia](https://img.shields.io/badge/Spigot%20%7C%20Paper%20%7C%20Folia-supported-F7CF0D?style=flat-square)
[![License](https://img.shields.io/badge/license-GPLv3-lightgrey?style=flat-square)](LICENSE.md)

[Buy](#buy) · [Documentation](https://ecohub.wiki/wiki/actions) · [Features](#features) · [Build](#build) · [Discord](https://ecohub.wiki/discord) · [Donate](https://ecohub.wiki/donate)

</div>

---

## Features

- **No code.** Each action is one YAML file that pairs effects with the triggers and conditions that run them.
- **Small or large.** Take coins on death, autosell crops, run random server events or build a whole currency.
- **The eco effects system.** The same effects, conditions, filters, mutators and triggers as every other eco plugin.
- **Placeholders.** Read whether an action's conditions are met from any plugin that supports PlaceholderAPI.

## Buy

| | |
| --- | --- |
| **Actions** | [EcoHub](https://ecohub.wiki/resources/actions), [SpigotMC](https://www.spigotmc.org/resources/105298/), [BuiltByBit](https://builtbybit.com/resources/25184/) or [VoxelShop](https://polymart.org/resource/2873) |
| **Free version** | [EcoHub](https://ecohub.wiki/resources/actions-free) or [SpigotMC](https://www.spigotmc.org/resources/109738/) |
| **Requires** | [eco](https://ecohub.wiki/resources/eco) 2027.01 or newer |
| **Minecraft** | 1.21 or newer |
| **Server** | Paper (recommended), Spigot or Folia |

Put Actions and eco in `plugins/` and restart.

> [!IMPORTANT]
> **Coming from a version before 2027.01?** Back up your server and database, then update eco and all of your eco plugins
> together. Old and new versions do not work with each other. The [eco README](https://github.com/Auxilor/eco#download) has the
> details.

## Documentation

The [wiki](https://ecohub.wiki/wiki/actions) covers everything. Good places to start:

- [How to Make a Custom Action](ecohub/actions/how-to-make-a-custom-action.md)
- [PlaceholderAPI](ecohub/actions/placeholderapi.md)
- [Commands and Permissions](ecohub/actions/commands-and-permissions.md)
- [Plugin Config](ecohub/actions/plugin-config.md)

## Build

You need Java 25 or newer to run Gradle.

```bash
git clone https://github.com/Auxilor/Actions
cd Actions
./gradlew build
```

Add `-Pfree` to build the free version.

### API

`build.gradle.kts`

```kotlin
repositories {
    maven("https://ecohub.wiki/maven/api/")
}

dependencies {
    compileOnly("wiki.ecohub:Actions:2027.01")
}
```

Questions are welcome in the [Discord](https://ecohub.wiki/discord).

## License

Actions is licensed under the [GNU GPLv3](LICENSE.md).

---

<div align="center">

### Our hosting partner

<a href="https://bearded.wtf/eco"><img src="https://ecohub.wiki/api/public/media/beardedhost-wide" alt="BeardedHost"></a>

</div>
