package org.blackhole.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.blackhole.blockentity.InferiumACBlockEntity;
import org.blackhole.blockentity.PrudentiumACBlockEntity;
import org.jetbrains.annotations.Nullable;

public class PrudentiumAC extends BaseEntityBlock {
    public static final MapCodec<PrudentiumAC> CODEC = simpleCodec(PrudentiumAC::new);

    public PrudentiumAC(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL; // Чтобы блок не был невидимым
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        // ЗАМЕНИ ModBlockEntities.INFERIUM_AC.get() на свой реестр!
        return new PrudentiumACBlockEntity(pos, state);
    }

    // Открытие интерфейса при клике (Сделаем меню чуть позже)
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide) {
            BlockEntity be = level.getBlockEntity(pos);
            if (be instanceof PrudentiumACBlockEntity crafter) {
                player.openMenu(crafter, pos);
            }
        }
        return InteractionResult.SUCCESS;
    }

    // Регистрация тикера (чтобы крафтер работал каждый тик)
    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) return null; // Крафтим только на сервере
        return (lvl, pos, st, be) -> {
            if (be instanceof PrudentiumACBlockEntity crafter) {
                crafter.tick();
            }
        };
    }
}