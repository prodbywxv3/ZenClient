
package com.zen.client.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

import com.zen.client.ZENClient;

public class ClickGUI extends Screen {

    private static final int BACKGROUND = 0xE6101018;
    private static final int PURPLE = 0xFF9B59FF;
    private static final int PANEL = 0xFF1B1B27;

    public ClickGUI() {
        super(Text.literal("ZEN Client"));
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int centerY = height / 2;

        addDrawableChild(
            ButtonWidget.builder(
                Text.literal("Storage ESP: " +
                    (ZENClient.STORAGE_ESP.isEnabled()
                        ? "ON" : "OFF")),
                button -> {
                    ZENClient.STORAGE_ESP.toggle();
                    button.setMessage(Text.literal(
                        "Storage ESP: " +
                        (ZENClient.STORAGE_ESP.isEnabled()
                            ? "ON" : "OFF")
                    ));
                }
            ).dimensions(centerX - 85, centerY, 170, 24).build()
        );
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        renderBackground(context, mouseX, mouseY, delta);

        int x = width / 2 - 110;
        int y = height / 2 - 75;

        context.fill(x, y, x + 220, y + 150, BACKGROUND);
        context.fill(x, y, x + 220, y + 3, PURPLE);

        context.drawText(
            textRenderer,
            "ZEN CLIENT",
            x + 12,
            y + 12,
            PURPLE,
            false
        );

        context.fill(x + 10, y + 38,
                     x + 210, y + 39, PANEL);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
