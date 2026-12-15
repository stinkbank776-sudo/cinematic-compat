package com.cinematicapothic.compat;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Marks a block's menu provider as one that must be opened together with the block position.
 * {@code ServerPlayerMixin} unwraps it and opens the real provider with {@code openMenu(provider, pos)}.
 */
public record PosMenuProvider(MenuProvider delegate, BlockPos pos) implements MenuProvider {

    /**
     * Blocks from Shadows_of_Fire's mods (Apothic Enchanting's table and Library, and the other mods built on
     * Placebo) create their client menu from a packet that carries the block position.
     */
    public static boolean needsPosition(BlockState state) {
        return state.getBlock().getClass().getName().startsWith("dev.shadowsoffire.");
    }

    @Override
    public Component getDisplayName() {
        return delegate.getDisplayName();
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return delegate.createMenu(id, inventory, player);
    }
}
