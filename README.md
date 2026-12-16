# Inventory shortcut

Client-only Fabric mod for Minecraft Java 26.3. In the Creative inventory, a permanent item source appears using the supplied slot texture. Clicking it puts the configured item on the cursor.

When Mod Menu is installed, its config button opens a screen with an item ID field, Enable toggle, and Done button. The settings are stored in `config/inventory-shortcut.properties`. Invalid item IDs revert to the last saved valid ID. Mod Menu is optional; the shortcut works without it and is enabled by default.

## Development

- Java 25
- Fabric Loader 0.20.1 or newer
- Minecraft 26.3
- No Fabric API required; Mod Menu is optional and only adds the configuration screen

Build with `gradlew.bat build` on Windows. The JAR is created in `build/libs/`.

## Installation

Copy the JAR into the `mods` folder of a Fabric Minecraft 26.3 instance. The mod is client-only and does not need to be installed on a server.
