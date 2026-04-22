package org.blackhole;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.blackhole.blockentity.PrudentiumACBlockEntity;
import org.blackhole.blocks.*;

import java.util.function.Supplier;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MysticalAutocrafters.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MysticalAutocrafters.MODID);

    // --- РЕГИСТРАЦИЯ БЛОКОВ ---
    // Используем свойства железа (требует кирку, прочность 5.0)
    public static final DeferredBlock<Block> INFERIUM_AC = registerBlock("inferium_autocrafter",
            () -> new InferiumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> PRUDENTIUM_AC = registerBlock("prudentium_autocrafter",
            () -> new PrudentiumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> TERTIUM_AC = registerBlock("tertium_autocrafter",
            () -> new TertiumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> IMPERIUM_AC = registerBlock("imperium_autocrafter",
            () -> new ImperiumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> SUPREMIUM_AC = registerBlock("supremium_autocrafter",
            () -> new SupreiumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> INSANIUM_AC = registerBlock("insanium_autocrafter",
            () -> new InsaniumAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    public static final DeferredBlock<Block> AWAKENED_AC = registerBlock("awakened_autocrafter",
            () -> new AwakenedAC(BlockBehaviour.Properties.of().requiresCorrectToolForDrops().strength(5.0F)));

    // Вспомогательный метод: регистрирует блок И сразу создает предмет для него
    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
    }
}