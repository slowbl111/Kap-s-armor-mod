package dev.noodle.inventoryarmorhide.mixin;

import dev.noodle.inventoryarmorhide.ArmorPreviewState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin {
    @Unique private static LivingEntity kapsArmorMod$previewEntity;
    @Unique private static ItemStack kapsArmorMod$head = ItemStack.EMPTY;
    @Unique private static ItemStack kapsArmorMod$chest = ItemStack.EMPTY;
    @Unique private static ItemStack kapsArmorMod$legs = ItemStack.EMPTY;
    @Unique private static ItemStack kapsArmorMod$feet = ItemStack.EMPTY;

    @Inject(
        method = "drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V",
        at = @At("HEAD")
    )
    private static void kapsArmorMod$hidePreviewEquipment(
        DrawContext context,
        int x1, int y1, int x2, int y2, int size,
        float scale, float mouseX, float mouseY,
        LivingEntity entity,
        CallbackInfo ci
    ) {
        if (!ArmorPreviewState.isEnabled() || entity != MinecraftClient.getInstance().player) return;

        // The inventory preview is rendered through a deferred render queue. Temporarily
        // remove armor while its render state is captured, then restore it immediately.
        kapsArmorMod$previewEntity = entity;
        kapsArmorMod$head = entity.getEquippedStack(EquipmentSlot.HEAD);
        kapsArmorMod$chest = entity.getEquippedStack(EquipmentSlot.CHEST);
        kapsArmorMod$legs = entity.getEquippedStack(EquipmentSlot.LEGS);
        kapsArmorMod$feet = entity.getEquippedStack(EquipmentSlot.FEET);

        entity.equipStack(EquipmentSlot.HEAD, ItemStack.EMPTY);
        entity.equipStack(EquipmentSlot.CHEST, ItemStack.EMPTY);
        entity.equipStack(EquipmentSlot.LEGS, ItemStack.EMPTY);
        entity.equipStack(EquipmentSlot.FEET, ItemStack.EMPTY);
    }

    @Inject(
        method = "drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V",
        at = @At("RETURN")
    )
    private static void kapsArmorMod$restoreEquipment(
        DrawContext context,
        int x1, int y1, int x2, int y2, int size,
        float scale, float mouseX, float mouseY,
        LivingEntity entity,
        CallbackInfo ci
    ) {
        if (kapsArmorMod$previewEntity != entity) return;

        entity.equipStack(EquipmentSlot.HEAD, kapsArmorMod$head);
        entity.equipStack(EquipmentSlot.CHEST, kapsArmorMod$chest);
        entity.equipStack(EquipmentSlot.LEGS, kapsArmorMod$legs);
        entity.equipStack(EquipmentSlot.FEET, kapsArmorMod$feet);

        kapsArmorMod$previewEntity = null;
        kapsArmorMod$head = ItemStack.EMPTY;
        kapsArmorMod$chest = ItemStack.EMPTY;
        kapsArmorMod$legs = ItemStack.EMPTY;
        kapsArmorMod$feet = ItemStack.EMPTY;
    }
}
