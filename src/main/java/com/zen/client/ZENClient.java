
package com.zen.client;

import net.fabricmc.api.ClientModInitializer;
import com.zen.client.modules.ModuleManager;
import com.zen.client.modules.StorageESP;

public class ZENClient implements ClientModInitializer {

    public static final String NAME = "ZEN";
    public static final String VERSION = "1.0.0";

    public static final ModuleManager MODULE_MANAGER =
        new ModuleManager();

    public static StorageESP STORAGE_ESP;

    @Override
    public void onInitializeClient() {

        STORAGE_ESP = new StorageESP();

        MODULE_MANAGER.register(STORAGE_ESP);

        System.out.println("ZEN Client initialized!");
        System.out.println("Storage ESP registered!");
    }
}
