package dev.noodle.inventoryarmorhide.mixin;

import dev.noodle.inventoryarmorhide.ArmorPreviewState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public abstract class ArmorFeatureRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void inventoryArmorHide$hidePreviewArmor(
        MatrixStack matrices,
        OrderedRenderCommandQueue queue,
        int light,
        BipedEntityRenderState state,
        float limbAngle,
        float limbDistance,
        CallbackInfo ci
    ) {
        if (ArmorPreviewState.isEnabled() && ArmorPreviewState.isRenderingInventoryPreview()) {
            ci.cancel();
        }
    }
}
