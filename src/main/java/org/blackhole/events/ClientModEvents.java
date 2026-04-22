package org.blackhole.events;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.blackhole.ModMenuTypes;
import org.blackhole.MysticalAutocrafters;
import org.blackhole.screens.*;

@EventBusSubscriber(modid = MysticalAutocrafters.MODID, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        // Связываем логику Меню (Сервер) с Картинкой Экрана (Клиент)
        event.register(ModMenuTypes.INFERIUM_AC_MENU.get(), InferiumACScreen::new);
        event.register(ModMenuTypes.AWAKENED_AC_MENU.get(), AwakenedACScreen::new);
        event.register(ModMenuTypes.IMPERIUM_AC_MENU.get(), ImperiumACScreen::new);
        event.register(ModMenuTypes.INSANIUM_AC_MENU.get(), InsaniumACScreen::new);
        event.register(ModMenuTypes.PRUDENTIUM_AC_MENU.get(), PrudentiumACScreen::new);
        event.register(ModMenuTypes.SUPREMIUM_AC_MENU.get(), SupremiumACScreen::new);
        event.register(ModMenuTypes.TERTIUM_AC_MENU.get(), TertiumACScreen::new);
    }
}
