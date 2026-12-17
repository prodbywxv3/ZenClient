
package com.zen.client;

import net.fabricmc.api.ClientModInitializer;

public class ZENClient implements ClientModInitializer {

    public static final String NAME = "ZEN";
    public static final String VERSION = "1.0.0";

    @Override
    public void onInitializeClient() {
        System.out.println("ZEN Client initialized!");
    }
}
