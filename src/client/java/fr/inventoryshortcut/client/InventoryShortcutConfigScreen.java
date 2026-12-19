package fr.inventoryshortcut.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class InventoryShortcutConfigScreen extends Screen {
    private final Screen parent;
    private EditBox itemField;
    private ItemStack preview;

    public InventoryShortcutConfigScreen(Screen parent) {
        super(Component.literal("Inventory shortcut"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerY = height / 2;
        preview = InventoryShortcutClient.getPreviewStack();
        addRenderableWidget(Button.builder(toggleLabel(), button -> {
            InventoryShortcutClient.setEnabled(!InventoryShortcutClient.isEnabled());
            button.setMessage(toggleLabel());
        }).bounds(width / 2 - 100, centerY - 38, 200, 20).build());
        itemField = addRenderableWidget(new EditBox(font, width / 2 - 100, centerY + 13, 200, 20, Component.literal("Item ID")));
        itemField.setMaxLength(256);
        itemField.setValue(InventoryShortcutClient.getItemId());
        itemField.setResponder(value -> {
            Identifier id = Identifier.tryParse(value);
            preview = net.minecraft.client.Minecraft.getInstance().level != null && id != null && BuiltInRegistries.ITEM.containsKey(id)
                    ? new ItemStack(BuiltInRegistries.ITEM.getValue(id))
                    : InventoryShortcutClient.getPreviewStack();
        });
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> {
            InventoryShortcutClient.setItemId(itemField.getValue());
            onClose();
        }).bounds(8, height - 28, 100, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        graphics.centeredText(font, Component.literal("Item ID"), width / 2, height / 2 + 1, 0xFFFFFFFF);
        if (preview != null && !preview.isEmpty()) {
            graphics.item(preview, width / 2 + 112, height / 2 + 15);
        } else {
            graphics.centeredText(font, "Preview in world", width / 2 + 160, height / 2 + 19, 0xFFAAAAAA);
        }
    }

    private static Component toggleLabel() {
        return Component.literal("Enable: " + (InventoryShortcutClient.isEnabled() ? "On" : "Off"));
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }
}

