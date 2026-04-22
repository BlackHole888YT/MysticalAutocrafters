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
import org.blackhole.gui.gui_tiers.ImperiumACMenu;
import org.jetbrains.annotations.Nullable;

import static org.blackhole.AutoCraftersValues.energyAC;
import static org.blackhole.AutoCraftersValues.speedAC;

public class ImperiumACBlockEntity extends BaseACBlockEntity {

    public ImperiumACBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.IMPERIUM_AC_BE.get(), pos, state);
    }

    @Override
    public int getCraftTime() {
        return speedAC(AutoCraftersValues.Tiers.IMPERIUM);
    }

    @Override
    public int getEnergyPerTick() {
        return energyAC(AutoCraftersValues.Tiers.IMPERIUM);
    }

    // Заголовок интерфейса
    @Override
    public Component getDisplayName() {
        return Component.translatable("mystical_autocrafters.gui.imperium.autocrafter_name");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInv, Player player) {
        return new ImperiumACMenu(id, playerInv, this.inventory, this.data); // Вернем меню позже
    }
}