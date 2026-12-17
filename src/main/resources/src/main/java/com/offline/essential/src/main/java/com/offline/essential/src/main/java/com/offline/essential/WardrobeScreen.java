package com.offline.essential;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class WardrobeScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget usernameField;

    public WardrobeScreen(Screen parent) {
        super(Text.literal("Offline Essential Wardrobe"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 4;

        this.usernameField = new TextFieldWidget(this.textRenderer, centerX - 100, startY, 135, 20, Text.literal("Username"));
        this.usernameField.setMaxLength(16);
        this.usernameField.setText(this.client.getSession().getUsername());
        this.addDrawableChild(this.usernameField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Set Name"), button -> {
            OfflineEssentialClient.setOfflineUsername(this.usernameField.getText());
        }).dimensions(centerX + 40, startY, 60, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Skin: " + SkinCapeManager.getCurrentSkinName()), button -> {
            SkinCapeManager.cycleSkin();
            button.setMessage(Text.literal("Skin: " + SkinCapeManager.getCurrentSkinName()));
        }).dimensions(centerX - 100, startY + 30, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Model: " + (SkinCapeManager.slimArms ? "Slim (Alex)" : "Classic (Steve)")), button -> {
            SkinCapeManager.slimArms = !SkinCapeManager.slimArms;
            button.setMessage(Text.literal("Model: " + (SkinCapeManager.slimArms ? "Slim (Alex)" : "Classic (Steve)")));
        }).dimensions(centerX - 100, startY + 60, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Custom Cape: " + (SkinCapeManager.capeEnabled ? "ON" : "OFF")), button -> {
            SkinCapeManager.capeEnabled = !SkinCapeManager.capeEnabled;
            button.setMessage(Text.literal("Custom Cape: " + (SkinCapeManager.capeEnabled ? "ON" : "OFF")));
        }).dimensions(centerX - 100, startY + 90, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), button -> {
            this.client.setScreen(this.parent);
        }).dimensions(centerX - 100, startY + 130, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 0xFFFFFF);
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            Text.literal("Put skin .png files & cape.png in /offline_essential/"),
            this.width / 2,
            this.height - 30,
            0xAAAAAA
        );
    }
}
