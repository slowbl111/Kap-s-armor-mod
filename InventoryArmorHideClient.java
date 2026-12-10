package dev.noodle.inventoryarmorhide;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class InventoryArmorHideClient implements ClientModInitializer {
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.kaps_armor_mod.toggle",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_K,
            KeyBinding.Category.create(Identifier.of("kaps_armor_mod", "general"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                ArmorPreviewState.toggle();
                if (client.player != null) {
                    client.player.sendMessage(Text.literal("Kap's Armor Mod: inventory armor " +
                        (ArmorPreviewState.isEnabled() ? "hidden" : "shown")), true);
                }
            }
        });
    }
}
