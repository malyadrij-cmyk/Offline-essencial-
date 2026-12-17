package com.offline.essential.mixin;

import com.mojang.authlib.GameProfile;
import com.offline.essential.SkinCapeManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListEntry.class)
public class PlayerListEntryMixin {
    @Shadow @Final private GameProfile profile;

    @Inject(method = "getSkinTextures", at = @At("RETURN"), cancellable = true)
    private void overrideLocalSkinAndCape(CallbackInfoReturnable<SkinTextures> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && this.profile.getId().equals(client.player.getUuid())) {
            SkinTextures original = cir.getReturnValue();
            Identifier skin = SkinCapeManager.customSkinId != null ? SkinCapeManager.customSkinId : original.texture();
            Identifier cape = (SkinCapeManager.capeEnabled && SkinCapeManager.customCapeId != null)
                ? SkinCapeManager.customCapeId
                : original.capeTexture();
            SkinTextures.Model model = SkinCapeManager.slimArms ? SkinTextures.Model.SLIM : SkinTextures.Model.WIDE;

            cir.setReturnValue(new SkinTextures(
                skin,
                original.textureUrl(),
                cape,
                original.elytraTexture(),
                model,
                original.secure()
            ));
        }
    }
}
