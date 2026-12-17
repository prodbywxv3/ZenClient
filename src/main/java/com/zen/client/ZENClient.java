
package com.zen.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import com.zen.client.gui.ClickGUI;
import com.zen.client.modules.ModuleManager;
import com.zen.client.modules.StorageESP;

public class ZENClient implements ClientModInitializer {

    public static final ModuleManager MODULE_MANAGER =
        new ModuleManager();

    public static StorageESP STORAGE_ESP;

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {

        STORAGE_ESP = new StorageESP();
        MODULE_MANAGER.register(STORAGE_ESP);

        openGuiKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.zen.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                client.setScreen(new ClickGUI());
            }
        });

        System.out.println("ZEN Client initialized!");
    }
}
