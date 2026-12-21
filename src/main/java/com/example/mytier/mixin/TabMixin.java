package com.example.mytier.mixin;

import com.example.mytier.TierData;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerTabOverlay.class)
public class TabMixin {
    @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
    private void mytier$tab(PlayerInfo info, CallbackInfoReturnable<Component> cir) {
        if (TierData.isMe(info.getProfile().id())) {
            cir.setReturnValue(TierData.tag(cir.getReturnValue()));
        }
    }
}
