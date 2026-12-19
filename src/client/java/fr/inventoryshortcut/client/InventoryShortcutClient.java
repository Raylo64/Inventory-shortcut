package fr.inventoryshortcut.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class InventoryShortcutClient implements ClientModInitializer {
    private static final Path CONFIG = Path.of("config", "inventory-shortcut.properties");
    private static boolean enabled = true;
    private static String itemId = "minecraft:wooden_axe";
    private static String cachedStackItemId;
    private static ItemStack cachedPreviewStack;

    @Override
    public void onInitializeClient() {
        Properties properties = new Properties();
        try {
            if (Files.exists(CONFIG)) {
                try (var reader = Files.newBufferedReader(CONFIG)) {
                    properties.load(reader);
                }
            }
            enabled = Boolean.parseBoolean(properties.getProperty("enabled", "true"));
            String savedItemId = properties.getProperty("item", itemId);
            if (isValidItemId(savedItemId)) itemId = savedItemId;
        } catch (IOException ignored) {
            enabled = true;
        }
    }

    public static boolean isEnabled() {
        return enabled;
    }

    public static String getItemId() { return itemId; }

    public static boolean setItemId(String value) {
        if (!isValidItemId(value)) return false;
        itemId = value;
        save();
        return true;
    }

    public static net.minecraft.world.item.Item getItem() {
        return BuiltInRegistries.ITEM.getValue(Identifier.parse(itemId));
    }

    public static ItemStack getPreviewStack() {
        if (net.minecraft.client.Minecraft.getInstance().level == null) return ItemStack.EMPTY;
        if (cachedPreviewStack == null || !itemId.equals(cachedStackItemId)) {
            cachedStackItemId = itemId;
            cachedPreviewStack = new ItemStack(getItem());
        }
        return cachedPreviewStack;
    }

    private static boolean isValidItemId(String value) {
        Identifier id = Identifier.tryParse(value);
        return id != null && BuiltInRegistries.ITEM.containsKey(id);
    }

    public static void setEnabled(boolean value) {
        enabled = value;
        save();
    }

    private static void save() {
        Properties properties = new Properties();
        properties.setProperty("enabled", Boolean.toString(enabled));
        properties.setProperty("item", itemId);
        try {
            Files.createDirectories(CONFIG.getParent());
            try (var writer = Files.newBufferedWriter(CONFIG)) {
                properties.store(writer, "Inventory shortcut settings");
            }
        } catch (IOException exception) {
            System.err.println("Could not save Inventory shortcut settings: " + exception.getMessage());
        }
    }
}
