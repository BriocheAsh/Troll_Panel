package org.briocheash.troll_panel.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class TrollPanelCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                Commands.literal("trollpanel")
                        .executes(context -> {
                            context.getSource().sendSuccess(
                                    () -> Component.literal("Ouverture du Troll Panel..."),
                                    false
                            );
                            return 1;
                        })
        );
    }
}
