# 古兽肉排（Ancient Beast Steak）

一个 Java 版 Minecraft（NeoForge）模组，添加了一种新食物「古兽肉排」。

## 功能

| 食物 | 饥饿值 | 饱和度 |
|---|---|---|
| 古兽肉排 | 4 | 3 |

- 在创造模式的「食物与饮品」物品栏里可以找到。
- 生存模式里目前还没有合成配方（后续可以加）。

## 支持的版本

- Minecraft **26.1.2**
- NeoForge **26.1.2.130** 及以上
- 需要 **Java 25**

## 安装

1. 安装 NeoForge 26.1.2。
2. 把 `ancientbeast-1.0.0.jar` 放进游戏的 `mods` 文件夹。
3. 启动游戏。

## 自己构建

需要 JDK 25 和 Gradle 9.2.1（项目自带 `gradlew`，首次会自动下载）。

```bash
./gradlew build
```

构建好的模组在 `build/libs/ancientbeast-1.0.0.jar`。

本项目为国内网络准备了镜像配置：NeoForge 依赖走官方 ForgeCDN 镜像
`neoforged.forgecdn.net`，Gradle 分发包走腾讯云镜像。

## 作者

somewitch-es

## 许可

MIT
