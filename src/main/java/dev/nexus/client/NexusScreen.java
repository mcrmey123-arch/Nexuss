package dev.nexus.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * First NEXUS Click GUI pass. Module rows are local UI toggles only;
 * feature behavior is connected incrementally in later milestones.
 */
public final class NexusScreen extends Screen {
    private static final String[] MODULES = {
        "Coordinates HUD",
        "Waypoints",
        "Performance",
        "Inventory QoL"
    };

    private static final String[] DESCRIPTIONS = {
        "Show your current position on screen.",
        "Save and manage your own locations.",
        "Client-side visual and performance options.",
        "Small inventory convenience features."
    };

    private static final boolean[] ENABLED = new boolean[MODULES.length];

    private int selectedModule = -1;

    public NexusScreen() {
        super(Component.literal("NEXUS"));
    }

    public static boolean isModuleEnabled(String moduleName) {
        for (int i = 0; i < MODULES.length; i++) {
            if (MODULES[i].equals(moduleName)) {
                return ENABLED[i];
            }
        }
        return false;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        int panelWidth = Math.min(520, this.width - 32);
        int panelHeight = Math.min(330, this.height - 32);
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(0, 0, this.width, this.height, 0x99050912);
        graphics.fill(left - 1, top - 1, left + panelWidth + 1, top + panelHeight + 1, 0xFF7652E8);
        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xFF10121D);

        graphics.fill(left, top, left + panelWidth, top + 54, 0xFF171A2A);
        graphics.fill(left, top + 53, left + panelWidth, top + 55, 0xFF7652E8);
        graphics.text(this.font, "NEXUS", left + 20, top + 14, 0xFFFFFFFF, true);
        graphics.text(this.font, "CLIENT  /  MODULES", left + 91, top + 17, 0xFF9B91C8, false);
        graphics.text(this.font, "RIGHT SHIFT  •  CLOSE", left + panelWidth - 151, top + 19, 0xFF8D91A8, false);

        int sidebarRight = left + 126;
        graphics.fill(left, top + 55, sidebarRight, top + panelHeight, 0xFF141725);
        graphics.text(this.font, "OVERVIEW", left + 17, top + 76, 0xFFB7A7FF, false);
        graphics.text(this.font, "Modules", left + 17, top + 103, 0xFFFFFFFF, true);
        graphics.text(this.font, "Settings", left + 17, top + 128, 0xFF777D96, false);
        graphics.text(this.font, "NEXUS 0.1.0", left + 17, top + panelHeight - 24, 0xFF777D96, false);

        int contentLeft = sidebarRight + 18;
        graphics.text(this.font, "MODULES", contentLeft, top + 72, 0xFFFFFFFF, true);
        graphics.text(this.font, "Left-click: toggle   •   Right-click: details", contentLeft, top + 88, 0xFF858BA3, false);

        for (int i = 0; i < MODULES.length; i++) {
            int rowTop = top + 111 + i * 47;
            int rowBottom = rowTop + 39;
            boolean hovered = mouseX >= contentLeft && mouseX <= left + panelWidth - 18
                && mouseY >= rowTop && mouseY <= rowBottom;
            int cardColor = hovered ? 0xFF25283B : 0xFF1C2030;
            graphics.fill(contentLeft, rowTop, left + panelWidth - 18, rowBottom, cardColor);
            graphics.fill(contentLeft, rowTop, contentLeft + 3, rowBottom, ENABLED[i] ? 0xFF55D6B0 : 0xFF454A60);
            graphics.text(this.font, MODULES[i], contentLeft + 12, rowTop + 7, 0xFFF3F2FA, true);
            graphics.text(this.font, DESCRIPTIONS[i], contentLeft + 12, rowTop + 22, 0xFF9298AE, false);

            int pillLeft = left + panelWidth - 70;
            int pillColor = ENABLED[i] ? 0xFF245C58 : 0xFF35394B;
            graphics.fill(pillLeft, rowTop + 10, pillLeft + 42, rowTop + 29, pillColor);
            graphics.text(this.font, ENABLED[i] ? "ON" : "OFF", pillLeft + 12, rowTop + 16,
                ENABLED[i] ? 0xFF9AF5DE : 0xFFB2B6C8, false);
        }

        if (selectedModule >= 0) {
            graphics.fill(contentLeft, top + panelHeight - 31, left + panelWidth - 18, top + panelHeight - 12, 0xFF24213A);
            graphics.text(this.font, "DETAILS: " + MODULES[selectedModule] + " — configuration coming soon",
                contentLeft + 8, top + panelHeight - 25, 0xFFC6B9FF, false);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();

        int panelWidth = Math.min(520, this.width - 32);
        int panelHeight = Math.min(330, this.height - 32);
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;
        int contentLeft = left + 144;

        for (int i = 0; i < MODULES.length; i++) {
            int rowTop = top + 111 + i * 47;
            if (mouseX >= contentLeft && mouseX <= left + panelWidth - 18
                && mouseY >= rowTop && mouseY <= rowTop + 39) {
                if (button == 1) {
                    ENABLED[i] = !ENABLED[i];
                    selectedModule = -1;
                } else if (button == 3) {
                    selectedModule = i;
                }
                return true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
