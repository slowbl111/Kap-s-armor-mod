package dev.noodle.inventoryarmorhide;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class KapsArmorModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new SettingsScreen(parent);
    }

    private static final class SettingsScreen extends Screen {
        private final Screen parent;
        private ButtonWidget toggleButton;

        private SettingsScreen(Screen parent) {
            super(Text.literal("Kap's Armor Mod Settings"));
            this.parent = parent;
        }

        @Override
        protected void init() {
            int center = this.width / 2;
            toggleButton = this.addDrawableChild(ButtonWidget.builder(toggleText(), button -> {
                ArmorPreviewState.toggle();
                button.setMessage(toggleText());
            }).dimensions(center - 100, this.height / 2 - 10, 200, 20).build());

            this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button ->
                this.client.setScreen(parent)
            ).dimensions(center - 100, this.height / 2 + 20, 200, 20).build());
        }

        private static Text toggleText() {
            return Text.literal("Hide inventory armor: " + (ArmorPreviewState.isEnabled() ? "ON" : "OFF"));
        }

        @Override
        public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
            this.renderBackground(context, mouseX, mouseY, delta);
            context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 45, 0xFFFFFF);
            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public void close() { this.client.setScreen(parent); }
    }
}
