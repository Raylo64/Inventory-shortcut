package fr.inventoryshortcut.client;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class InventoryShortcutConfigScreen extends Screen {
    private final Screen parent;
    private Button toggle;
    private EditBox itemField;

    public InventoryShortcutConfigScreen(Screen parent) {
        super(Component.literal("Inventory shortcut"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        itemField = addRenderableWidget(new EditBox(font, width / 2 - 100, height / 2 + 37, 200, 20, Component.literal("Item ID")));
        itemField.setMaxLength(256);
        itemField.setValue(InventoryShortcutClient.getItemId());
        toggle = addRenderableWidget(Button.builder(toggleLabel(), button -> {
            InventoryShortcutClient.setEnabled(!InventoryShortcutClient.isEnabled());
            button.setMessage(toggleLabel());
        }).bounds(width / 2 - 100, height / 2 - 10, 200, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.done"), button -> {
            if (!InventoryShortcutClient.setItemId(itemField.getValue())) {
                itemField.setValue(InventoryShortcutClient.getItemId());
            }
            onClose();
        })
                .bounds(8, height - 28, 100, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.centeredText(font, Component.literal("Item ID"), width / 2, height / 2 + 25, 0xFFFFFFFF);
    }

    private static Component toggleLabel() {
        return Component.literal("Enable: " + (InventoryShortcutClient.isEnabled() ? "On" : "Off"));
    }

    @Override
    public void onClose() {
        minecraft.gui.setScreen(parent);
    }
}
