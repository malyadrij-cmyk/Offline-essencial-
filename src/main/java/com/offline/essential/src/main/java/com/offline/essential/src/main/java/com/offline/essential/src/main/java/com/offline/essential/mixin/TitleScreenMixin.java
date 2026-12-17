package com.offline.essential.mixin;

import com.offline.essential.WardrobeScreen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    protected TitleScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("RETURN"))
    private void addEssentialButtons(CallbackInfo ci) {
        int rightX = this.width - 95;
        int startY = this.height / 4 + 48;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Wardrobe"), button -> {
            this.client.setScreen(new WardrobeScreen(this));
        }).dimensions(rightX, startY, 85, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Account"), button -> {
            this.client.setScreen(new WardrobeScreen(this));
        }).dimensions(rightX, startY + 24, 85, 20).build());
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void renderPlayerTag(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        String user = this.client.getSession().getUsername();
        context.drawTextWithShadow(this.textRenderer, "§b[Offline Essential] §f" + user, this.width - 140, this.height / 4 + 32, 0xFFFFFF);
    }
}
