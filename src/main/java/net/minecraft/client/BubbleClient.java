
package com.bubble.client;

import com.bubble.client.module.ModuleManager;

public class BubbleClient {

    public static final String NAME = "Bubble Client";
    public static final String VERSION = "1.0";

    private static ModuleManager moduleManager;

    public static void init() {
        moduleManager = new ModuleManager();

        System.out.println("[Bubble] Bubble Client initialized!");
        System.out.println("[Bubble] Version: " + VERSION);
    }

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }
}
