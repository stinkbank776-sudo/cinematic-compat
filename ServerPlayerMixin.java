package com.cinematicapothic.compat.mixin;

import com.cinematicapothic.compat.PosMenuProvider;
import java.util.OptionalInt;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Opens a marked provider with NeoForge's position-carrying overload, as the block itself would. */
@Mixin(value = ServerPlayer.class, remap = false)
public abstract class ServerPlayerMixin {

    @Inject(method = "openMenu(Lnet/minecraft/world/MenuProvider;)Ljava/util/OptionalInt;",
            at = @At("HEAD"), cancellable = true)
    private void cinematicApothic$openWithPosition(MenuProvider menu, CallbackInfoReturnable<OptionalInt> cir) {
        if (menu instanceof PosMenuProvider marked) {
            cir.setReturnValue(((ServerPlayer) (Object) this).openMenu(marked.delegate(), marked.pos()));
        }
    }
}
