
package com.zen.client;

import net.fabricmc.api.ClientModInitializer;
import com.zen.client.modules.ModuleManager;

public class ZENClient implements ClientModInitializer {

    public static final String NAME = "ZEN";
    public static final String VERSION = "1.0.0";

    public static final ModuleManager MODULE_MANAGER =
        new ModuleManager();

    @Override
    public void onInitializeClient() {
        System.out.println("ZEN Client initialized!");
        System.out.println("Version: " + VERSION);
    }

    public static ModuleManager getModuleManager() {
        return MODULE_MANAGER;
    }
}

