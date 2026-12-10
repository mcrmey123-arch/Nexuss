package dev.nexus.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.BlockPos;

/** Renders the player's current block coordinates when the module is enabled. */
public final class CoordinatesHud {
    private CoordinatesHud() {
    }

    public static void render(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null
            || client.gui.hud.isHidden()
            || client.gui.screen() != null
            || !NexusScreen.isModuleEnabled("Coordinates HUD")) {
            return;
        }

        BlockPos position = client.player.blockPosition();
        String coordinates = "XYZ: " + position.getX() + ", "
            + position.getY() + ", " + position.getZ();

        graphics.fill(5, 5, 5 + client.font.width(coordinates) + 10, 23, 0x990D1020);
        graphics.fill(5, 5, 7, 23, 0xFF7652E8);
        graphics.text(client.font, coordinates, 11, 10, 0xFFF3F2FA, true);
    }
}
