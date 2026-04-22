package org.blackhole;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.blackhole.gui.gui_tiers.*;

import static org.blackhole.MysticalAutocrafters.MODID;

public class ModMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(BuiltInRegistries.MENU, MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<InferiumACMenu>> INFERIUM_AC_MENU =
            MENUS.register("inferium_ac_menu", () -> IMenuTypeExtension.create(InferiumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<PrudentiumACMenu>> PRUDENTIUM_AC_MENU =
            MENUS.register("prudentium_ac_menu", () -> IMenuTypeExtension.create(PrudentiumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<TertiumACMenu>> TERTIUM_AC_MENU =
            MENUS.register("tertium_ac_menu", () -> IMenuTypeExtension.create(TertiumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<ImperiumACMenu>> IMPERIUM_AC_MENU =
            MENUS.register("imperium_ac_menu", () -> IMenuTypeExtension.create(ImperiumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<SupremiumACMenu>> SUPREMIUM_AC_MENU =
            MENUS.register("supremium_ac_menu", () -> IMenuTypeExtension.create(SupremiumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<InsaniumACMenu>> INSANIUM_AC_MENU =
            MENUS.register("insanium_ac_menu", () -> IMenuTypeExtension.create(InsaniumACMenu::new));

    public static final DeferredHolder<MenuType<?>, MenuType<AwakenedACMenu>> AWAKENED_AC_MENU =
            MENUS.register("awakened_ac_menu", () -> IMenuTypeExtension.create(AwakenedACMenu::new));


    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
