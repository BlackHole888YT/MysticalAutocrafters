package org.blackhole;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.blackhole.blockentity.*;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MysticalAutocrafters.MODID);

    // --- РЕГИСТРАЦИЯ BLOCK ENTITIES ---
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<InferiumACBlockEntity>> INFERIUM_AC_BE =
            BLOCK_ENTITIES.register("inferium_autocrafter", () ->
                    BlockEntityType.Builder.of(InferiumACBlockEntity::new, ModBlocks.INFERIUM_AC.get()).build(null));


    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PrudentiumACBlockEntity>> PRUDENTIUM_AC_BE =
            BLOCK_ENTITIES.register("prudentium_autocrafter", () ->
                    BlockEntityType.Builder.of(PrudentiumACBlockEntity::new, ModBlocks.PRUDENTIUM_AC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TertiumACBlockEntity>> TERTIUM_AC_BE =
            BLOCK_ENTITIES.register("tertium_autocrafter", () ->
                    BlockEntityType.Builder.of(TertiumACBlockEntity::new, ModBlocks.TERTIUM_AC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ImperiumACBlockEntity>> IMPERIUM_AC_BE =
            BLOCK_ENTITIES.register("imperium_autocrafter", () ->
                    BlockEntityType.Builder.of(ImperiumACBlockEntity::new, ModBlocks.IMPERIUM_AC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SupremiumACBlockEntity>> SUPREMIUM_AC_BE =
            BLOCK_ENTITIES.register("supremium_autocrafter", () ->
                    BlockEntityType.Builder.of(SupremiumACBlockEntity::new, ModBlocks.SUPREMIUM_AC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<InsaniumACBlockEntity>> INSANIUM_AC_BE =
            BLOCK_ENTITIES.register("insanium_autocrafter", () ->
                    BlockEntityType.Builder.of(InsaniumACBlockEntity::new, ModBlocks.INSANIUM_AC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AwakenedACBlockEntity>> AWAKENED_AC_BE =
            BLOCK_ENTITIES.register("awakened_autocrafter", () ->
                    BlockEntityType.Builder.of(AwakenedACBlockEntity::new, ModBlocks.AWAKENED_AC.get()).build(null));


    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
