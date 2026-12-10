# Kap's Armor Mod

A client-side Fabric mod for Minecraft 1.21.11, made by **k1yrr**.

## What it does

- Hides equipped armor on your own player model preview in the inventory screen.
- Keeps the armor icons visible in the four equipment slots.
- Does not unequip armor or change armor protection, enchantments, or attributes.
- Does not hide armor on players in the world or on other players.

## Bug reports

For bugs or issues, contact **u7mh on Discord**.

## Build

Requirements: Java 21 and Gradle 8.14 or newer compatible with Fabric Loom 1.14.

From this folder, run:

```bash
gradle build
```

The mod jar will be created in `build/libs/`. Put the resulting jar in your Minecraft instance's `mods` folder. Fabric Loader is required.

## Notes

This is source code, not a prebuilt jar. The mixins target the Yarn 1.21.11+build.6 mappings. If your launcher uses a different Minecraft version, do not install this build unchanged.
