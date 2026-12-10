package dev.noodle.inventoryarmorhide.mixin;

import dev.noodle.inventoryarmorhide.ArmorPreviewState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {
    /**
     * Minecraft 1.21.11 builds a separate render-state snapshot for the inventory
     * player preview. Clear armor only on that snapshot, not on the real player.
     * This keeps equipped items, armor slots, protection, and world rendering intact.
     */
    @Inject(
        method = "drawEntity(Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/client/render/entity/state/EntityRenderState;",
        at = @At("RETURN")
    )
    private static void kapsArmorMod$hideArmorInInventoryPreview(
        LivingEntity entity,
        CallbackInfoReturnable<EntityRenderState> cir
    ) {
        if (!ArmorPreviewState.isEnabled()) return;
        if (entity != MinecraftClient.getInstance().player) return;

        EntityRenderState renderState = cir.getReturnValue();
        if (renderState instanceof BipedEntityRenderState bipedState) {
            bipedState.equippedHeadStack = ItemStack.EMPTY;
            bipedState.equippedChestStack = ItemStack.EMPTY;
            bipedState.equippedLegsStack = ItemStack.EMPTY;
            bipedState.equippedFeetStack = ItemStack.EMPTY;
        }
    }
}
