
package com.bubble.client.gui;

import com.bubble.client.BubbleClient;
import com.bubble.client.module.Module;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class ClickGUI extends GuiScreen {

    private static final int PANEL_WIDTH = 300;
    private static final int ROW_HEIGHT = 32;

    private int panelX;
    private int panelY;

    @Override
    public void initGui() {
        panelX = (width - PANEL_WIDTH) / 2;
        panelY = (height - 240) / 2;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        int panelHeight = 75 +
                BubbleClient.getModuleManager()
                .getModules().size() * ROW_HEIGHT;

        Gui.drawRect(
                panelX,
                panelY,
                panelX + PANEL_WIDTH,
                panelY + panelHeight,
                0xEE151522
        );

        // Header
        Gui.drawRect(
                panelX,
                panelY,
                panelX + PANEL_WIDTH,
                panelY + 38,
                0xFF24243A
        );

        drawString(
                fontRendererObj,
                "BUBBLE CLIENT",
                panelX + 12,
                panelY + 8,
                0xFFB58CFF
        );

        drawString(
                fontRendererObj,
                "1.8.9  |  MODULES",
                panelX + 12,
                panelY + 46,
                0xFFAAAAAA
        );

        int index = 0;

        for (Module module :
                BubbleClient.getModuleManager().getModules()) {

            int rowY = panelY + 70 + index * ROW_HEIGHT;

            boolean hovered =
                    mouseX >= panelX + 8 &&
                    mouseX <= panelX + PANEL_WIDTH - 8 &&
                    mouseY >= rowY &&
                    mouseY <= rowY + ROW_HEIGHT - 3;

            Gui.drawRect(
                    panelX + 8,
                    rowY,
                    panelX + PANEL_WIDTH - 8,
                    rowY + ROW_HEIGHT - 3,
                    hovered ? 0xFF303047 : 0xFF20202E
            );

            drawString(
                    fontRendererObj,
                    module.getName(),
                    panelX + 18,
                    rowY + 10,
                    0xFFFFFFFF
            );

            String status = module.isEnabled()
                    ? "ON" : "OFF";

            int statusColor = module.isEnabled()
                    ? 0xFF9B78FF : 0xFF888888;

            drawString(
                    fontRendererObj,
                    status,
                    panelX + PANEL_WIDTH - 42,
                    rowY + 10,
                    statusColor
            );

            index++;
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(
            int mouseX,
            int mouseY,
            int mouseButton
    ) throws IOException {

        if (mouseButton == 0) {

            int index = 0;

            for (Module module :
                    BubbleClient.getModuleManager().getModules()) {

                int rowY = panelY + 70 + index * ROW_HEIGHT;

                if (mouseX >= panelX + 8 &&
                    mouseX <= panelX + PANEL_WIDTH - 8 &&
                    mouseY >= rowY &&
                    mouseY <= rowY + ROW_HEIGHT - 3) {

                    module.toggle();
                    break;
                }

                index++;
            }
        }

        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode)
            throws IOException {

        if (keyCode == 1) {
            mc.displayGuiScreen(null);
            return;
        }

        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
