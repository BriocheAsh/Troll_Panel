package org.briocheash.troll_panel.network;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.mojang.authlib.GameProfile;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Zombie;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class TrollActionHandler {

    private static final Map<UUID, Long> COOLDOWNS = new HashMap<>();
    private static final long COOLDOWN_MS = 3000;

    public static void handle(TrollActionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
           ServerPlayer player = (ServerPlayer) context.player();
           var level = player.serverLevel();

           long now = System.currentTimeMillis();
           long lastUse = COOLDOWNS.getOrDefault(player.getUUID(), 0L);

           if (now - lastUse < COOLDOWN_MS) {
               return;
           }
           COOLDOWNS.put(player.getUUID(), now);

           switch (payload.action()) {
               case LIGHTNING -> {
                   LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);

                   if (lightning != null) {
                       lightning.setPos(player.getX(), player.getY(), player.getZ());
                       level.addFreshEntity(lightning);
                   }
               }
               case CHICKENS -> {
                   for (int i = 0; i < 5; i++) {
                       Chicken chicken = EntityType.CHICKEN.create(level);
                       if (chicken != null) {
                           chicken.setPos(player.getX(), player.getY(), player.getZ());
                           level.addFreshEntity(chicken);
                       }
                   }
               }
               case CONFUSION -> {
                   player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200, 0));
               }
               case FAKE_CREEPER -> {
                   Creeper creeper = EntityType.CREEPER.create(level);
                   if (creeper != null) {
                       var look = player.getLookAngle();
                       double x = player.getX() - look.x * 1;
                       double y = player.getY();
                       double z = player.getZ() - look.z * 1;
                       creeper.setPos(x, y, z);
                       level.addFreshEntity(creeper);
                       creeper.ignite();
                   }
               }
               case FAKE_PLAYER -> {

                   Zombie zombie = EntityType.ZOMBIE.create(level);
                   if  (zombie != null) {
                       var look = player.getLookAngle();
                       double x = player.getX() - look.x * 2;
                       double y = player.getY();
                       double z = player.getZ() - look.z * 2;
                       zombie.setPos(x, y, z);
                       zombie.setCustomName(Component.literal("Herobrine"));
                       zombie.setCustomNameVisible(true);
                       zombie.setNoAi(true);
                       level.addFreshEntity(zombie);
                   }
               }
               case TNT_RAIN -> {
                   for (int i = 0; i < 10; i++) {
                       PrimedTnt tnt = new PrimedTnt(
                               level,
                               player.getX() + (Math.random() * 6 - 3),
                               player.getY() + 10,
                               player.getZ() + (Math.random() * 6 - 3),
                               player
                       );
                       level.addFreshEntity(tnt);
                   }
               }
           }
        });
    }
}
