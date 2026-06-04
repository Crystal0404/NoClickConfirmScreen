package com.github.crystal0404.mods.nccs.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Cancellable;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @ModifyExpressionValue(
            method = "verifyCommand",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;" +
                            "isValidCommand(" +
                            "Lcom/mojang/brigadier/ParseResults;" +
                            ")Z",
                    ordinal = 0
            )
    )
    private boolean verifyCommandMixin(
            boolean original,
            @Cancellable CallbackInfoReturnable<ClientPacketListener.CommandCheckResult> cir
    ) {
        if (original) {
            cir.setReturnValue(ClientPacketListener.CommandCheckResult.NO_ISSUES);
        }
        return original;
    }
}
