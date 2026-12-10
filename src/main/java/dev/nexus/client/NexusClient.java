package dev.nexus.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * NEXUS client entrypoint.
 *
 * The Right Shift binding is reserved for the Click GUI. The first scaffold
 * intentionally reports the key press without opening a placeholder screen;
 * the GUI will be added once its 26.3 rendering API is verified.
 */
public final class NexusClient implements ClientModInitializer {
    private static final String CATEGORY = "NEXUS";

    @Override
    public void onInitializeClient() {
        KeyMapping openGui = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                "key.nexus.open_gui",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                Minecraft minecraft = Minecraft.getInstance();
                if (minecraft.player != null) {
                    minecraft.player.displayClientMessage(
                        Component.literal("NEXUS GUI is under construction."),
                        true
                    );
                }
            }
        });
    }
}
