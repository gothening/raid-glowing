## Overview

Find the last raider without searching every cave. Raid Glowing gives members of each incoming wave a glowing outline as they spawn.

## Features

- Only living members of the incoming wave qualify. Ordinary patrols are unaffected.
- Glowing has no countdown, particles or effect icon. It is not removed when the raid ends.
- Existing permanent glow is left alone. Temporary glow keeps its amplifier.

## Compatibility

Dedicated-server checks passed on Forge 47.4.12 for 1.20.1, NeoForge 21.1.259 for 1.21.1, and Fabric Loader 0.18.4 for 1.20.1 and 1.21.1. A test harness added one ordinary pillager and one raid member per server. Forge may warn about missing pack metadata.

## Dependencies

Use the matching loader. Fabric also requires Fabric API. KubeJS is not required.

## Installation

Download the matching JAR from [Releases](https://github.com/gothening/raid-glowing/releases). Put it in the server mods folder or your single-player instance. Remove duplicate scripts implementing the same effect. Restart the game or server.

---

## 中文介绍

在新一波袭击者生成时为它们添加发光轮廓，方便寻找藏在地形遮挡后的袭击者。

## 功能介绍

仅处理存活且属于当前袭击新一波的成员。普通巡逻队不受影响。发光没有倒计时，不显示粒子和图标。已有永久发光保持不变，临时发光沿用原等级。袭击结束时不会主动移除效果。

## 兼容性

独立服务端测试通过 Forge 1.20.1、NeoForge 1.21.1、Fabric 1.20.1 和 1.21.1。Forge 可能记录资源包元数据缺失警告。

## 依赖

使用对应加载器，Fabric 版另需 Fabric API。无需 KubeJS。

## 安装

从 https://github.com/gothening/raid-glowing/releases 下载对应版本的单个 JAR 放入服务端或单人实例的 mods 目录，避免与同功能脚本重复安装，重启后生效。
