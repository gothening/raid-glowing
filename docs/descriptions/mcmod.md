# 袭击发光 (Raid Glowing)

## 中文介绍

在新一波袭击者生成时为它们添加发光轮廓，方便寻找藏在地形遮挡后的袭击者。

## 功能介绍

仅处理存活且属于当前袭击新一波的成员。普通巡逻队不受影响。发光没有倒计时，不显示粒子和图标。已有永久发光保持不变，临时发光沿用原等级。袭击结束时不会主动移除效果。

## 使用方法

观察下一波袭击。

## 兼容性

独立服务端测试通过 Forge 1.20.1、NeoForge 1.21.1、Fabric 1.20.1 和 1.21.1。Forge 可能记录资源包元数据缺失警告。

## 依赖

使用对应加载器，Fabric 版另需 Fabric API。无需 KubeJS。

## 作者

Gothening

## 图片

Fabric 1.21.1 测试世界实拍。石砖墙后可见两名袭击成员的轮廓，普通掠夺者没有发光。
https://raw.githubusercontent.com/gothening/raid-glowing/main/assets/gallery/raid.png

## 物品与实体

仅处理原版 Raider 类型，无新增物品。

## 下载

https://github.com/gothening/raid-glowing/releases

## 更新记录
Raid Glowing 0.1.0 (Alpha)

Highlights incoming raid waves. Choose one JAR matching the loader and Minecraft version. Fabric requires Fabric API.

Dedicated-server tests passed on Forge 1.20.1, NeoForge 1.21.1 and Fabric 1.20.1 / 1.21.1. Forge may log a missing pack metadata warning. No custom data pack is required.

袭击发光首个测试版。请只安装与加载器及游戏版本匹配的一个文件。Fabric 另需 Fabric API。