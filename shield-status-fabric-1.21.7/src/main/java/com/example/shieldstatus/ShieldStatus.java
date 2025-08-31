
package com.example.shieldstatus;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.math.MatrixStack;

public class ShieldStatus implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("Shield Status Mod Loaded for 1.21.7!");
    }

    // Later you can add custom rendering logic for shield cooldown display
}
