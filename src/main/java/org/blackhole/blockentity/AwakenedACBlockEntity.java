package org.blackhole.blockentity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import org.blackhole.AutoCraftersValues;
import org.blackhole.BaseACBlockEntity;
import org.blackhole.ModBlockEntities;
import org.blackhole.gui.gui_tiers.AwakenedACMenu;
import org.jetbrains.annotations.Nullable;

import static org.blackhole.AutoCraftersValues.energyAC;
import static org.blackhole.AutoCraftersValues.speedAC;

public class AwakenedACBlockEntity extends BaseACBlockEntity {

    public AwakenedACBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.AWAKENED_AC_BE.get(), pos, state);
    }

    @Override
    public int getCraftTime() {
        return speedAC(AutoCraftersValues.Tiers.AWAKENED);
    }

    @Override
    public int getEnergyPerTick() {
        return energyAC(AutoCraftersValues.Tiers.AWAKENED);
    }

    // Заголовок интерфейса
    @Override
    public Component getDisplayName() {
        return Component.translatable("mystical_autocrafters.gui.awakened.autocrafter_name");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new AwakenedACMenu(id, playerInv, this.inventory, this.data);
    }
}