package com.offline.essential.mixin;

import com.offline.essential.WardrobeScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin extends Screen {
    protected GameMenuScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "initWidgets", at = @At("RETURN"))
    private void addPauseMenuEssentialButtons(CallbackInfo ci) {
        int rightX = this.width - 95;
        int startY = this.height / 4 + 24;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Wardrobe"), button -> {
            this.client.setScreen(new WardrobeScreen(this));
        }).dimensions(rightX, startY, 85, 20).build());
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void renderPausePlayerDoll(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (this.client != null && this.client.player != null) {
            int dollX = this.width - 52;
            int dollY = this.height / 4 + 135;
            InventoryScreen.drawEntity(
                context,
                dollX - 30,
                dollY - 75,
                dollX + 30,
                dollY + 10,
                32,
                0.0625F,
                mouseX,
                mouseY,
                this.client.player
            );
        }
    }
}
