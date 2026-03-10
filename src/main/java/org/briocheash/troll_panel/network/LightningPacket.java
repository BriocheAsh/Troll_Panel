package org.briocheash.troll_panel.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class LightningPacket {
    public static void handle(ServerPlayer player, IPayloadContext context) {
        context.enqueueWork(() -> {
            var level = player.serverLevel();
            LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);
            if (lightning != null) {
                lightning.moveTo(player.getX(), player.getY(), player.getZ());
                level.addFreshEntity(lightning);
            }
        });
    }
}
