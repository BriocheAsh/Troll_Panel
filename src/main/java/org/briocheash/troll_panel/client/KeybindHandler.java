package org.briocheash.troll_panel.client;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.briocheash.troll_panel.client.gui.TrollPanelScreen;
import org.lwjgl.glfw.GLFW;

import javax.swing.text.JTextComponent;

import static org.briocheash.troll_panel.Troll_panel.MODID;

@EventBusSubscriber(modid = MODID)
public class KeybindHandler {
    public static final KeyMapping OPEN_PANEL = new KeyMapping(
            "key.troll_panel.open",
            GLFW.GLFW_KEY_P,
            "key.categories.troll_panel"
    );

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        while (OPEN_PANEL.consumeClick()) {
            Minecraft.getInstance().setScreen(new TrollPanelScreen());
        }
    }
}
