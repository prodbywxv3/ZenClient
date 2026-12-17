
package com.zen.client.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

import com.zen.client.ZENClient;

public class ClickGUI extends Screen {

    public ClickGUI() {
        super(Text.literal("ZEN Client"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.addDrawableChild(
            ButtonWidget.builder(
                Text.literal("Storage ESP: " +
                    (ZENClient.STORAGE_ESP.isEnabled()
                        ? "ON" : "OFF")),
                button -> {
                    ZENClient.STORAGE_ESP.toggle();
                    button.setMessage(
                        Text.literal("Storage ESP: " +
                            (ZENClient.STORAGE_ESP.isEnabled()
                                ? "ON" : "OFF"))
                    );
                }
            ).dimensions(centerX - 75, centerY - 10, 150, 20).build()
        );
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
