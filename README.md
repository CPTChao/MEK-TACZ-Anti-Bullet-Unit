# MEK:TACZ防弹单元

[中文](#中文) | [English](#english)

---

## 中文

**MEK:TACZ防弹单元** 是一个 Minecraft 1.20.1 Forge 模组，为 [Mekanism](https://modrinth.com/mod/mekanism) 的 **MekaSuit** 添加了一枚「防弹单元」（MekaSuit 模块）。将单元装入任意一件 MekaSuit 后，MekaSuit 会消耗自身电量完全吸收 [TACZ](https://modrinth.com/mod/timeless-and-classics-zero) 枪械的子弹伤害——包括会无视护甲的穿甲弹（`tacz:bullet_ignore_armor`），避免被一枪毙命。

### 环境要求

| 项目 | 版本 |
|---|---|
| Minecraft | 1.20.1 |
| Forge | 47.x（已在 47.4.27 测试） |
| Mekanism | 10.4.x（已在 10.4.16 测试） |
| TACZ（Timeless and Classics Zero） | 1.1.8+ |

### 安装

1. 安装 Minecraft 1.20.1 + Forge 47.x。
2. 将 Mekanism、TACZ 与本模组 `MEK-TACZ-Anti-Bullet-Unit-1.0.0.jar` 放入 `mods/` 文件夹。
3. 启动游戏。

### 使用方法

1. 获取「防弹单元」：
   - 创造模式物品栏 →「战斗」分类；
   - 或按下方配方合成；
   - 或指令 `/give @s splqmod:anti_bullet_unit`。
2. 打开 **MekaSuit 模块界面**，把「防弹单元」装到任意一件 MekaSuit（头盔/胸甲/护腿/靴子）的模块槽中。
3. 确保 MekaSuit 有电。受到 TACZ 子弹伤害时，会自动按伤害扣除 MekaSuit 电量并完全免伤。

### 合成配方（工作台有序合成）

```
┌──────────────┬──────────────┬──────────────┐
│ 50 BMG 子弹  │ 5.56x45 子弹 │ .45 ACP 子弹 │
├──────────────┼──────────────┼──────────────┤
│ 终极供应器   │ 能量单元     │ 终极供应器   │
├──────────────┼──────────────┼──────────────┤
│ 反物质球     │ 反物质球     │ 反物质球     │
└──────────────┴──────────────┴──────────────┘
                 → 防弹单元 ×1
```

- 三种子弹均为 TACZ 的 `tacz:ammo` 物品，按 NBT `AmmoId` 区分：`tacz:50bmg`、`tacz:556x45`、`tacz:45acp`
- 终极供应器：`mekanism:ultimate_induction_provider`
- 能量单元：`mekanism:module_energy_unit`
- 反物质球：`mekanism:pellet_antimatter`

### 配置

配置文件位置：`config/splqmod-common.toml`

```toml
[anti_bullet_unit]
    # 每吸收 1 点伤害消耗的电量（FE），默认 50000
    energyPerDamage = 50000
    # 若为 true，则只吸收穿甲弹伤害；默认 false（吸收全部 TACZ 子弹伤害）
    onlyArmorPiercing = false
```

### 工作原理

- 本模组通过 Mekanism 的模块系统注册了一个自定义 `ICustomModule`（`ModuleAntiBulletUnit`），并在 `InterModEnqueueEvent` 中用 `MekanismIMC.addMekaSuitModules` 将其加入四件 MekaSuit 的可安装模块。
- 当玩家受到伤害时，Mekanism 的 `CommonPlayerTickHandler#onEntityAttacked` 会调用 `ItemMekaSuitArmor#tryAbsorbAll`；该逻辑会读取每个已启用模块的 `ICustomModule#getDamageAbsorbInfo`。
- 若伤害源属于 TACZ 的子弹伤害标签 `tacz:bullets`（覆盖 `tacz:bullet`、`tacz:bullet_ignore_armor`、`tacz:bullet_void`、`tacz:bullet_void_ignore_armor`），本模块返回吸收比例 `1.0` 与每点伤害耗电；电量足够时 Mekanism 会扣除对应 MekaSuit 电量并取消伤害事件。
- TACZ 子弹的穿甲部分通过 `Entity#hurt` 施加，同样会经过 Forge 的 `LivingAttackEvent`，因此穿甲弹也能被完整吸收。

### 从源码构建

需要 JDK 17。

```bash
./gradlew build
```

产物位于 `build/libs/MEK-TACZ-Anti-Bullet-Unit-1.0.0.jar`。
（`build.gradle` 会从本项目的上一级目录读取 `Mekanism-1.20.1-*.jar` 作为编译依赖。）

### 许可证

本项目基于 [MIT License](LICENSE) 开源。

---

## English

**MEK:TACZ Anti-Bullet Unit** is a Minecraft 1.20.1 Forge mod that adds an **Anti-Bullet Unit** (a MekaSuit module) for [Mekanism](https://modrinth.com/mod/mekanism)'s **MekaSuit**. Once installed into any MekaSuit piece, it consumes the suit's energy to fully absorb [TACZ](https://modrinth.com/mod/timeless-and-classics-zero) gun bullet damage — including armor-piercing rounds (`tacz:bullet_ignore_armor`) that bypass armor — so you won't get one-shot.

### Requirements

| Component | Version |
|---|---|
| Minecraft | 1.20.1 |
| Forge | 47.x (tested on 47.4.27) |
| Mekanism | 10.4.x (tested on 10.4.16) |
| TACZ (Timeless and Classics Zero) | 1.1.8+ |

### Installation

1. Install Minecraft 1.20.1 + Forge 47.x.
2. Put Mekanism, TACZ and `MEK-TACZ-Anti-Bullet-Unit-1.0.0.jar` into the `mods/` folder.
3. Launch the game.

### Usage

1. Obtain the **Anti-Bullet Unit**:
   - Creative inventory → Combat tab;
   - or craft it with the recipe below;
   - or use `/give @s splqmod:anti_bullet_unit`.
2. Open the **MekaSuit module GUI** and install the unit into the module slot of any MekaSuit piece (helmet / chestplate / leggings / boots).
3. Make sure the MekaSuit has energy. When hit by TACZ bullets, the suit's energy is consumed proportionally to the damage and the damage is fully absorbed.

### Crafting Recipe (shaped, crafting table)

```
┌────────────────┬────────────────┬────────────────┐
│ 50 BMG ammo    │ 5.56x45 ammo   │ .45 ACP ammo   │
├────────────────┼────────────────┼────────────────┤
│ Ultimate       │ Energy Unit    │ Ultimate       │
│ Induction      │                │ Induction      │
│ Provider       │                │ Provider       │
├────────────────┼────────────────┼────────────────┤
│ Antimatter     │ Antimatter     │ Antimatter     │
│ Pellet         │ Pellet         │ Pellet         │
└────────────────┴────────────────┴────────────────┘
                  → Anti-Bullet Unit ×1
```

- All three ammo types are TACZ's `tacz:ammo` item distinguished by the `AmmoId` NBT: `tacz:50bmg`, `tacz:556x45`, `tacz:45acp`
- Ultimate Induction Provider: `mekanism:ultimate_induction_provider`
- Energy Unit: `mekanism:module_energy_unit`
- Antimatter Pellet: `mekanism:pellet_antimatter`

### Configuration

Config file: `config/splqmod-common.toml`

```toml
[anti_bullet_unit]
    # Energy (FE) consumed per 1 point of damage absorbed. Default: 50000
    energyPerDamage = 50000
    # If true, only armor-piercing bullet damage is absorbed. Default: false (all TACZ bullet damage)
    onlyArmorPiercing = false
```

### How it works

- The mod registers a custom `ICustomModule` (`ModuleAntiBulletUnit`) through Mekanism's module system, and adds it to all four MekaSuit pieces with `MekanismIMC.addMekaSuitModules` in `InterModEnqueueEvent`.
- On damage, Mekanism's `CommonPlayerTickHandler#onEntityAttacked` calls `ItemMekaSuitArmor#tryAbsorbAll`, which queries `ICustomModule#getDamageAbsorbInfo` for every enabled module.
- When the damage source is in TACZ's bullet damage tag `tacz:bullets` (covering `tacz:bullet`, `tacz:bullet_ignore_armor`, `tacz:bullet_void`, `tacz:bullet_void_ignore_armor`), the module returns an absorption ratio of `1.0` plus an energy cost per damage point. If the suit has enough energy, Mekanism deducts the energy from that MekaSuit piece and cancels the damage event.
- TACZ applies the armor-piercing portion of a bullet via `Entity#hurt`, which also goes through Forge's `LivingAttackEvent`, so armor-piercing rounds are fully absorbed as well.

### Building from source

Requires JDK 17.

```bash
./gradlew build
```

The output jar is `build/libs/MEK-TACZ-Anti-Bullet-Unit-1.0.0.jar`.
(`build.gradle` reads `Mekanism-1.20.1-*.jar` from the parent directory of this project as a compile-time dependency.)

### License

This project is licensed under the [MIT License](LICENSE).
