
package com.bubble.client.modules.render;

import com.bubble.client.module.Category;
import com.bubble.client.module.Module;

import net.minecraft.client.Minecraft;

public class FullbrightModule extends Module {

    private float previousGamma;

    public FullbrightModule() {
        super(
            "Fullbright",
            "Makes dark areas brighter",
            Category.RENDER
        );
    }

    @Override
    protected void onEnable() {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc != null && mc.gameSettings != null) {
            previousGamma = mc.gameSettings.gammaSetting;
            mc.gameSettings.gammaSetting = 100.0F;
        }
    }

    @Override
    protected void onDisable() {
        Minecraft mc = Minecraft.getMinecraft();

        if (mc != null && mc.gameSettings != null) {
            mc.gameSettings.gammaSetting = previousGamma;
        }
    }
}
