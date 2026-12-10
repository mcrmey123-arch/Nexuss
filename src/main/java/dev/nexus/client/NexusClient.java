package dev.nexus.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/** Client entrypoint for NEXUS. */
public final class NexusClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("nexus", "main")
    );

    @Override
    public void onInitializeClient() {
        KeyMapping openGui = KeyBindingHelper.registerKeyMapping(
            new KeyMapping(
                "key.nexus.open_gui",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_RSHIFT,
                CATEGORY
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                if (client.screen instanceof NexusScreen) {
                    client.gui.setScreen(null);
                } else if (client.screen == null) {
                    client.gui.setScreen(new NexusScreen());
                }
            }
        });
    }
}
