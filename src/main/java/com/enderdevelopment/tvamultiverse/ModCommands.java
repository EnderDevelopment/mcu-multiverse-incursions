package com.enderdevelopment.tvamultiverse;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class ModCommands {
    private ModCommands() {}
    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, access, environment) -> dispatcher.register(
            Commands.literal("tva").then(Commands.literal("status").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal("T.V.A. scan: timeline stable. Incursion risk monitored by the Multiversal Tree."), false);
                return Command.SINGLE_SUCCESS;
            }))));
    }
}
