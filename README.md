# Raid Glowing

## Overview

Find the last raider without searching every cave. Raid Glowing gives members of each incoming wave a glowing outline as they spawn.

## Features

- Only living members of the incoming wave qualify. Ordinary patrols are unaffected.
- Glowing has no countdown, particles or effect icon. It is not removed when the raid ends.
- Existing permanent glow is left alone. Temporary glow keeps its amplifier.

## Gallery

![Two raiders outlined behind a stone brick wall](https://raw.githubusercontent.com/gothening/raid-glowing/main/assets/gallery/raid.png)

Fabric 1.21.1 test world. Two incoming raiders are visible through the wall. The ordinary pillager has no outline.

## Compatibility

Dedicated-server checks passed on Forge 47.4.12 for 1.20.1, NeoForge 21.1.259 for 1.21.1, and Fabric Loader 0.18.4 for 1.20.1 and 1.21.1. A test harness added one ordinary pillager and one raid member per server. Forge may warn about missing pack metadata.

## Dependencies

Use the matching loader. Fabric also requires Fabric API. KubeJS is not required.

## Installation

Download the matching JAR from [Releases](https://github.com/gothening/raid-glowing/releases). Put it in the server mods folder or your single-player instance. Remove duplicate scripts implementing the same effect. Restart the game or server.

## Configuration

No configuration file.

## Usage

Start a raid and watch the next incoming wave. The mod does not retroactively mark existing raiders.

## Build

Use Gradle 8.13 with JDK 21. Install JDK 17 for the 1.20.1 toolchain. Run gradle clean build in the chosen versions subdirectory.

## Credits

Gothening · Java port of raid_glowing.js.

## License

All rights reserved.

## Downloads

[GitHub Releases](https://github.com/gothening/raid-glowing/releases)
