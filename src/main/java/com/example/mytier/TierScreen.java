package com.example.mytier;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class TierScreen extends Screen {
    private final Screen parent;
    private final String mode;

    public TierScreen(Screen parent, String mode) {
        super(Component.literal(mode + " tier"));
        this.parent = parent;
        this.mode = mode;
    }

    @Override
    protected void init() {
        for (int i = 0; i < TierData.TIERS.length; i++) {
            String tier = TierData.TIERS[i];
            addRenderableWidget(Button.builder(Component.literal(tier), b -> pick(tier))
                    .bounds(width / 2 - 105 + (i % 2) * 110, 40 + (i / 2) * 23, 100, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("None"), b -> pick(null))
                .bounds(width / 2 - 105, 160, 100, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Back"), b -> onClose())
                .bounds(width / 2 + 5, 160, 100, 20).build());
    }

    private void pick(String tier) {
        TierData.set(mode, tier);
        onClose();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, 20, 0xFFFFFFFF);
    }

    @Override
    public void onClose() { minecraft.setScreen(parent); }
}
