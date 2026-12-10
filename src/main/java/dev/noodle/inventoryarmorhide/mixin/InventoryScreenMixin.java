package dev.noodle.inventoryarmorhide.mixin;

import dev.noodle.inventoryarmorhide.ArmorPreviewState;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {
    @Inject(
        method = "drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V",
        at = @At("HEAD")
    )
    private static void inventoryArmorHide$startPreview(
        DrawContext context,
        int x1, int y1, int x2, int y2, int size,
        float scale, float mouseX, float mouseY,
        LivingEntity entity,
        CallbackInfo ci
    ) {
        ArmorPreviewState.setRenderingInventoryPreview(true);
    }

    @Inject(
        method = "drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V",
        at = @At("RETURN")
    )
    private static void inventoryArmorHide$endPreview(
        DrawContext context,
        int x1, int y1, int x2, int y2, int size,
        float scale, float mouseX, float mouseY,
        LivingEntity entity,
        CallbackInfo ci
    ) {
        ArmorPreviewState.setRenderingInventoryPreview(false);
    }
}
