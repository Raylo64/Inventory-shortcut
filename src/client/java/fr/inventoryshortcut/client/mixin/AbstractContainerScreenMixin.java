package fr.inventoryshortcut.client.mixin;

import net.minecraft.client.Minecraft;
import fr.inventoryshortcut.client.InventoryShortcutClient;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
    private static final int SLOT_SIZE = 22;
    private static final Identifier SLOT_BACKGROUND = Identifier.fromNamespaceAndPath("inventory_shortcut", "gui/shortcut_slot");
    private static final Identifier SLOT_HIGHLIGHT_BACK = Identifier.withDefaultNamespace("container/slot_highlight_back");
    private static final Identifier SLOT_HIGHLIGHT_FRONT = Identifier.withDefaultNamespace("container/slot_highlight_front");

    @Inject(method = "extractCarriedItem", at = @At("HEAD"))
    private void inventoryShortcut$drawExtraSlot(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        int mouseX = graphics.mouseX();
        int mouseY = graphics.mouseY();
        Object target = this;
        if (!(target instanceof CreativeModeInventoryScreen screen)) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (!InventoryShortcutClient.isEnabled() || minecraft.gameMode == null || minecraft.gameMode.getPlayerMode() != GameType.CREATIVE) {
            return;
        }

        int x = screen.width / 2 + 108;
        int y = screen.height / 2 - SLOT_SIZE / 2;
        boolean hovered = mouseX >= x && mouseX < x + SLOT_SIZE && mouseY >= y && mouseY < y + SLOT_SIZE;
        if (hovered) {
            graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_HIGHLIGHT_BACK, x - 1, y - 1, 24, 24);
        }
        graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_BACKGROUND, x, y, SLOT_SIZE, SLOT_SIZE);
        ItemStack axe = InventoryShortcutClient.getPreviewStack();
        graphics.item(axe, x + 3, y + 3);
        if (hovered) {
            graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_HIGHLIGHT_FRONT, x - 1, y - 1, 24, 24);
            graphics.setTooltipForNextFrame(minecraft.font, axe, mouseX, mouseY);
        }
    }
}
