package com.example.mytier;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ModeScreen extends Screen {
    private final Screen parent;

    public ModeScreen(Screen parent) {
        super(Component.literal("Choose a gamemode"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        for (int i = 0; i < TierData.MODES.length; i++) {
            String mode = TierData.MODES[i];
            String tier = TierData.tier(mode);
            String label = TierData.icon(mode) + " " + mode + (tier == null ? "" : ": " + tier) + (mode.equals(TierData.active()) ? " (shown)" : "");
            addRenderableWidget(Button.builder(Component.literal(label), b -> minecraft.setScreen(new TierScreen(this, mode)))
                    .bounds(width / 2 - 155 + (i % 2) * 160, 45 + (i / 2) * 24, 150, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(width / 2 - 75, 150, 150, 20).build());
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, title, width / 2, 20, 0xFFFFFFFF);
    }

    @Override
    public void onClose() { minecraft.setScreen(parent); }
}
