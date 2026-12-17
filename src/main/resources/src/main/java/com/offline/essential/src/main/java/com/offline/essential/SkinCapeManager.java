package com.offline.essential;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SkinCapeManager {
    public static final Path FOLDER = FabricLoader.getInstance().getGameDir().resolve("offline_essential");
    public static Identifier customSkinId = null;
    public static Identifier customCapeId = null;
    public static boolean slimArms = false;
    public static boolean capeEnabled = true;

    private static List<File> skinFiles = new ArrayList<>();
    private static int currentSkinIndex = -1;

    public static void init() {
        File dir = FOLDER.toFile();
        if (!dir.exists()) {
            dir.mkdirs();
        }
        refreshFiles();
    }

    public static void refreshFiles() {
        skinFiles.clear();
        File dir = FOLDER.toFile();
        File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(".png"));
        if (files != null) {
            for (File f : files) {
                if (f.getName().equalsIgnoreCase("cape.png")) {
                    loadCape(f);
                } else {
                    skinFiles.add(f);
                }
            }
        }
        if (!skinFiles.isEmpty() && currentSkinIndex == -1) {
            currentSkinIndex = 0;
            loadSkin(skinFiles.get(0));
        }
    }

    public static void cycleSkin() {
        refreshFiles();
        if (skinFiles.isEmpty()) {
            customSkinId = null;
            return;
        }
        currentSkinIndex = (currentSkinIndex + 1) % skinFiles.size();
        loadSkin(skinFiles.get(currentSkinIndex));
    }

    private static void loadSkin(File file) {
        try (FileInputStream stream = new FileInputStream(file)) {
            NativeImage image = NativeImage.read(stream);
            Identifier id = Identifier.of("offlineessential", "skins/" + file.getName().toLowerCase().replaceAll("[^a-z0-9_]", "_"));
            MinecraftClient.getInstance().getTextureManager().registerTexture(id, new NativeImageBackedTexture(() -> id.toString(), image));
            customSkinId = id;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void loadCape(File file) {
        try (FileInputStream stream = new FileInputStream(file)) {
            NativeImage image = NativeImage.read(stream);
            Identifier id = Identifier.of("offlineessential", "capes/custom_cape");
            MinecraftClient.getInstance().getTextureManager().registerTexture(id, new NativeImageBackedTexture(() -> id.toString(), image));
            customCapeId = id;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getCurrentSkinName() {
        if (skinFiles.isEmpty() || currentSkinIndex < 0 || currentSkinIndex >= skinFiles.size()) {
            return "Default";
        }
        return skinFiles.get(currentSkinIndex).getName();
    }
}
