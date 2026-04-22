package org.blackhole.tabs;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.blackhole.ModBlocks;
import org.blackhole.MysticalAutocrafters;
import org.blackhole.items.ModItems;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MysticalAutocrafters.MODID);

    public static final Supplier<CreativeModeTab> MAIN_TAB = TABS.register("mystical_autocrafters_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("mystical_autocrafters.tab.mystical_autocrafters_tab"))
                    .icon(() -> new ItemStack(ModBlocks.INFERIUM_AC.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModBlocks.INFERIUM_AC.get());
                        output.accept(ModBlocks.PRUDENTIUM_AC.get());
                        output.accept(ModBlocks.TERTIUM_AC.get());
                        output.accept(ModBlocks.IMPERIUM_AC.get());
                        output.accept(ModBlocks.SUPREMIUM_AC.get());
                        output.accept(ModBlocks.AWAKENED_AC.get());
                        output.accept(ModBlocks.INSANIUM_AC.get());
                        output.accept(ModItems.prosperity_gear.get());
                    }).build()
    );

    public static void register(IEventBus bus){
        TABS.register(bus);
    }
}
