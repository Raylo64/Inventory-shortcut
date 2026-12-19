# Inventory shortcut

Client-only Fabric mod for Minecraft Java 26.4. In the Creative inventory, a permanent item source appears. Clicking it puts the configured item on the cursor.

When Mod Menu is installed, there is a config menu. The settings are stored in `config/inventory-shortcut.properties`. Invalid item IDs revert to the last saved valid ID.

## Development

- Java 25
- Fabric Loader 0.20.1 or newer
- Minecraft 26.4
- No Fabric API required; Mod Menu is optional and only adds the configuration screen

Build with `gradlew.bat build` on Windows. The JAR is created in `build/libs/`.

## Installation

Copy the JAR into the `mods` folder of a Fabric Minecraft 26.4 instance. The mod is client-only and does not need to be installed on a server.

## Numérotisation des version (SemVer):
- 1 — changement majeur.
- 0 — Update vers une nouvelle version de Minecraft.
- 9 — correction ou petite amélioration.
