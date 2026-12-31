# Raid Glowing

## Overview

Find the last raider without searching every cave. Raid Glowing gives members of each incoming wave a glowing outline as they spawn.

## Features

- Only living members of the incoming wave qualify. Ordinary patrols are unaffected.
- Glowing has no countdown, particles or effect icon. It is not removed when the raid ends.
- Existing permanent glow is left alone. Temporary glow keeps its amplifier.

## Usage

Start a raid and watch the next incoming wave. The mod does not retroactively mark existing raiders.

## Dependencies

Use the matching loader. Fabric also requires Fabric API. KubeJS is not required.

## Compatibility

Dedicated-server checks passed on Forge 47.4.12 for 1.20.1, NeoForge 21.1.259 for 1.21.1, and Fabric Loader 0.18.4 for 1.20.1 and 1.21.1. A test harness added one ordinary pillager and one raid member per server. Forge may warn about missing pack metadata.

## Gallery

![Two raiders outlined behind a stone brick wall](https://raw.githubusercontent.com/gothening/raid-glowing/main/assets/gallery/raid.png)

Fabric 1.21.1 test world. Two incoming raiders are visible through the wall. The ordinary pillager has no outline.

## Source

[GitHub](https://github.com/gothening/raid-glowing)
