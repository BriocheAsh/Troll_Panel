package org.briocheash.troll_panel.network;

import net.neoforged.neoforge.network.PacketDistributor;

public class TrollNetwork {
    public static void sendAction(TrollAction action) {
        System.out.println("Sending Action packet");
        PacketDistributor.sendToServer(new TrollActionPayload(action));
    }
}
