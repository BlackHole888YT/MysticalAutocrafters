package org.blackhole;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.blackhole.items.ModItems;
import org.blackhole.tabs.ModCreativeTabs;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MysticalAutocrafters.MODID)
public class MysticalAutocrafters {

    public static final String MODID = "mystical_autocrafters";

    public MysticalAutocrafters(IEventBus modEventBus, ModContainer modContainer) {
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
