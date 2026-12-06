# 🎣 AutoFish Mod (Fabric)

A lightweight client-side Minecraft mod for automatic fishing
and automated mob combat, featuring native game mechanics,
real-time statistics, and an in-game configuration menu.

---

## ✨ Features

### 🎣 AutoFish

- Automatic fishing
- Smart detection of fish bites
- Configurable recast delay
- Water target validation
- Real-time fishing statistics
- Main-hand and off-hand fishing rod support

### ⚔️ AutoAttack

- Automatic attacks against mobs under the crosshair
- Sword and axe support
- Mace smash attack support
- Native Minecraft attack cooldown
- Native Minecraft attack execution
- No automatic movement
- No automatic aiming
- No automatic target selection
- No direct attacks against players
- No direct attacks against tamed animals

Mace attacks are only performed while falling and when
Minecraft's native smash attack conditions are satisfied.

### 🛡️ Automation Management

- Only one automation mode can be active at a time
- Automatic switching between fishing and combat
- Automation continues while the chat is open
- Automation pauses while inventory or other blocking
  interfaces are open
- Automation resumes when blocking interfaces are closed
- Automatic deactivation on death or disconnection
- Automation remains disabled after reconnecting

### ⚙️ General Features

- Dynamic HUD
- In-game configuration menu
- Persistent JSON settings
- English and Brazilian Portuguese keybinding translations
- Client-side only (no server-side mod required)

---

## 📊 HUD Information

### AutoFish

- Automation status
- Fish caught
- Treasure items
- Junk items
- Session time

### AutoAttack

- Automation status
- Session time

The HUD automatically adapts to the active automation mode
and disappears when automation is disabled.

---

## 🎮 Controls

| Default key | Action |
|-------------|--------|
| Numpad 7 | Toggle AutoFish |
| Numpad 8 | Toggle AutoAttack |
| H | Toggle HUD |
| M | Toggle messages |
| O | Open configuration menu |

All keybindings can be changed through the Minecraft
Controls menu.

Existing installations may retain previously configured
keybindings. Reset the corresponding keybinding to restore
its new default value.

---

## ⚙️ Configuration

Settings are stored in:

`config/autofish.json`

Available settings:

- HUD visibility
- Message display
- Minimum recast delay
- Maximum recast delay

---

## 🛠️ Requirements

| Component | Version |
|-----------|---------|
| Minecraft Java Edition | 26.3 |
| Fabric Loader | 0.20.1 or compatible newer version |
| Fabric API | 0.169.0+26.3 |
| Java | 25 |
| Fabric Loom (development) | 1.19.7 |
| Gradle (development) | 9.8.0 |

---

## 📦 Installation

1. Install Fabric Loader for Minecraft 26.3.
2. Download the compatible Fabric API.
3. Place Fabric API and the AutoFish JAR in your mods folder.
4. Launch Minecraft using the Fabric profile.
5. Configure the keybindings if necessary.

---

## 🚀 Build

Clone the repository and run:

```bash
./gradlew clean build
```

The compiled JAR is generated in:

`build/libs/`

To launch the development client:

```bash
./gradlew runClient
```

---

## 🏗️ Architecture

```text
AutoFishClient
    |
    +-- AutomationManager
    |       |
    |       +-- NONE
    |       +-- FISHING
    |       |       +-- AutoFishController
    |       |
    |       +-- ATTACKING
    |               +-- AutoAttackController
    |
    +-- HudRenderer
    +-- AutoFishConfig
```

The automation manager coordinates mutually exclusive
automation modes and manages their lifecycle.

AutoAttack uses Minecraft's native attack mechanics instead
of implementing custom weapon cooldowns or damage formulas.

---

## ⚠️ Multiplayer Usage

Only use automation features on servers where they are
explicitly permitted.

AutoAttack does not directly target players. However,
native sweeping attacks and mace knockback may affect
nearby entities.

The mod does not bypass server-side combat validation.

---

## 🧠 About the Project

This project was built as part of a personal technical
laboratory focused on:

- Game automation
- Client-side modding
- Real-time systems
- Software architecture
- Native game mechanics integration
- UI and configuration design
- Maintainability and version migration

---

## 📜 License

MIT License
