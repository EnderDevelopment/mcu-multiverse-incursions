package com.enderdevelopment.tvamultiverse;

import net.fabricmc.api.ModInitializer;

public class TvaMultiverseMod implements ModInitializer {
    public static final String MOD_ID = "tvamultiverse";
    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
