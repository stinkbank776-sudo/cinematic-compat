# Cinematic Interactions x Apothic Enchanting fix

NeoForge 1.21.1. Version 0.2.0.

1. Fixes the "Network Protocol Error / NullPointerException: buf is null" disconnect when Cinematic Interactions
   opens an Apothic Enchanting table (or Enchantment Library).
2. Shows Apothic's Eterna, Quanta, Arcana, Clues and Stable/Treasure flags on screen during the cinematic
   enchanting scene (a panel on the left edge).

## Why the disconnect happens
Apothic's menus are created on the client from a packet that carries the block position (`R.menuWithPos`,
Placebo's `MenuUtil$PosFactory`). Apothic's own block opens them with `player.openMenu(provider, pos)`.
Cinematic Interactions calls `player.openMenu(provider)`, which sends no position, so the client reads a null buffer.

## Get a jar (pick one)

### A. Build on your PC
1. Install JDK 21.
2. Put the Cinematic Interactions NeoForge 1.21.1 jar (0.18.30+) in `libs/` (it is only used to compile).
3. Run `gradlew.bat build` (Windows) or `./gradlew build`. The jar appears in `build/libs/`.

### B. Let GitHub build it (nothing to install)
1. Create a new GitHub repository and upload everything in this folder, including `libs/` with the
   Cinematic Interactions jar inside.
2. Open the repository's **Actions** tab, choose **Build jar**, click **Run workflow**.
3. When it finishes, open the run and download the **cinematic-apothic-compat** artifact (a zip with the jar).

## Install
Put the jar in `mods/` with Cinematic Interactions and Apothic Enchanting, then right-click the enchanting table.
