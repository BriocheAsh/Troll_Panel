package org.briocheash.troll_panel.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import org.briocheash.troll_panel.network.TrollAction;
import org.briocheash.troll_panel.network.TrollNetwork;

public class TrollPanelScreen extends Screen {
    public TrollPanelScreen() {
        super(Component.literal("Troll Panel"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        addRenderableWidget(Button.builder(
                Component.literal("Spawn Chickens"),
                button -> TrollNetwork.sendAction(TrollAction.CHICKENS)
        ).bounds(centerX - 100, centerY - 30, 200, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Lightning"),
                button -> TrollNetwork.sendAction(TrollAction.LIGHTNING)
        ).bounds(centerX - 100, centerY, 200, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Confusion"),
                button -> TrollNetwork.sendAction(TrollAction.CONFUSION)
        ).bounds(centerX - 100, centerY + 30, 200, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Fake Creeper"),
                button -> TrollNetwork.sendAction(TrollAction.FAKE_CREEPER)
        ).bounds(centerX - 100, centerY + 60, 200, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("Fake Player"),
                button -> TrollNetwork.sendAction(TrollAction.FAKE_PLAYER)
        ).bounds(centerX - 100, centerY + 90, 200, 20).build());

        addRenderableWidget(Button.builder(
                Component.literal("TNT Rain"),
                button -> TrollNetwork.sendAction(TrollAction.TNT_RAIN)
        ).bounds(centerX - 100, centerY + 120, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        renderBackground(graphics, mouseX, mouseY, partialTicks);
        super.render(graphics, mouseX, mouseY, partialTicks);
        graphics.drawCenteredString(
                this.font,
                "Troll Panel",
                this.width / 2,
                40,
                0xFFFFFF
        );

    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
