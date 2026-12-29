package com.enderdevelopment.tvamultiverse;

import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;

public final class ModEvents {
    private ModEvents() {}
    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> handler.getPlayer().sendSystemMessage(
            Component.literal("T.V.A. briefing: alternate Earths detected. Protect the heart of the Multiversal Tree.")));
    }
}
