package com.cinematicapothic.compat.mixin;

import com.cinematicapothic.compat.PosMenuProvider;
import dev.dyslexic.cinematic.station.MenuActions;
import dev.dyslexic.cinematic.station.StationKind;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Cinematic Interactions asks the block for its menu provider here, for the scene and for the plain-window fallback.
 * For blocks whose menu needs the block position we hand back a marked provider.
 */
@Mixin(value = MenuActions.class, remap = false)
public abstract class MenuActionsMixin {

    @Inject(method = "provider", at = @At("RETURN"), cancellable = true)
    private static void cinematicApothic$markProvider(ServerPlayer player, BlockPos pos, StationKind kind,
                                                      CallbackInfoReturnable<MenuProvider> cir) {
        MenuProvider provider = cir.getReturnValue();
        if (provider == null || provider instanceof PosMenuProvider) {
            return;
        }
        if (PosMenuProvider.needsPosition(player.level().getBlockState(pos))) {
            cir.setReturnValue(new PosMenuProvider(provider, pos));
        }
    }
}
