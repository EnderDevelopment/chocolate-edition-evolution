package com.example.chocolateedition;

import net.fabricmc.api.ModInitializer;

public final class ChocolateEditionMod implements ModInitializer {
    public static final String MOD_ID = "chocolateedition";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
