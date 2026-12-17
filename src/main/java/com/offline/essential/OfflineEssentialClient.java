package com.offline.essential;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.session.Session;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

public class OfflineEssentialClient implements ClientModInitializer {
    public static KeyBinding openWardrobeKey;

    @Override
    public void onInitializeClient() {
        SkinCapeManager.init();

        openWardrobeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.offlineessential.wardrobe",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            "category.offlineessential"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openWardrobeKey.wasPressed()) {
                client.setScreen(new WardrobeScreen(client.currentScreen));
            }
        });
    }

    public static void setOfflineUsername(String newName) {
        if (newName == null || newName.trim().isEmpty()) return;
        String cleanName = newName.trim();
        UUID offlineUuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + cleanName).getBytes(StandardCharsets.UTF_8));
        Session newSession = new Session(
            cleanName,
            offlineUuid,
            "0",
            Optional.empty(),
            Optional.empty(),
            Session.AccountType.LEGACY
        );
        MinecraftClient.getInstance().session = newSession;
    }
}
