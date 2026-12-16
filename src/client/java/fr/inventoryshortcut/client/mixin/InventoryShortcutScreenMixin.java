package fr.inventoryshortcut.client.mixin;

import net.minecraft.client.Minecraft;
import fr.inventoryshortcut.client.InventoryShortcutClient;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CreativeModeInventoryScreen.class)
public abstract class InventoryShortcutScreenMixin {
    private static final int SLOT_SIZE = 22;
    private int inventoryShortcut$sourceButton = -1;

    private int inventoryShortcut$slotX() {
        return ((CreativeModeInventoryScreen) (Object) this).width / 2 + 108;
    }

    private int inventoryShortcut$slotY() {
        return ((CreativeModeInventoryScreen) (Object) this).height / 2 - SLOT_SIZE / 2;
    }

    private boolean inventoryShortcut$isOnExtraSlot(double mouseX, double mouseY) {
        int x = inventoryShortcut$slotX();
        int y = inventoryShortcut$slotY();
        return mouseX >= x && mouseX < x + SLOT_SIZE && mouseY >= y && mouseY < y + SLOT_SIZE;
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void inventoryShortcut$takeAxe(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!InventoryShortcutClient.isEnabled() || minecraft.gameMode == null || minecraft.gameMode.getPlayerMode() != GameType.CREATIVE
                || (event.button() != 0 && event.button() != 1)
                || !inventoryShortcut$isOnExtraSlot(event.x(), event.y())) {
            return;
        }

        CreativeModeInventoryScreen screen = (CreativeModeInventoryScreen) (Object) this;
        inventoryShortcut$sourceButton = event.button();
        screen.getMenu().setCarried(new ItemStack(InventoryShortcutClient.getItem()));
        cir.setReturnValue(true);
    }

    @Inject(method = "mouseReleased", at = @At("HEAD"), cancellable = true)
    private void inventoryShortcut$consumeSourceSlotRelease(MouseButtonEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (event.button() == inventoryShortcut$sourceButton) {
            inventoryShortcut$sourceButton = -1;
            cir.setReturnValue(true);
        }
    }
}
