package org.blackhole.gui.gui_tiers;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.neoforged.neoforge.items.ItemStackHandler;
import org.blackhole.ModMenuTypes;
import org.blackhole.gui.BaseACMenu;

public class ImperiumACMenu extends BaseACMenu {

    // Конструктор для Клиента (вызывается, когда мы открываем меню)
    public ImperiumACMenu(int containerId, Inventory playerInv, FriendlyByteBuf extraData) {
        // На клиенте создаем пустой инвентарь на 13 слотов и "фейковую" дату из 4 переменных
        super(ModMenuTypes.IMPERIUM_AC_MENU.get(), containerId, playerInv, new ItemStackHandler(13), new SimpleContainerData(6));
    }

    // Конструктор для Сервера (вызывается из BlockEntity)
    public ImperiumACMenu(int containerId, Inventory playerInv, net.neoforged.neoforge.items.IItemHandler blockInv, ContainerData data) {
        super(ModMenuTypes.IMPERIUM_AC_MENU.get(), containerId, playerInv, blockInv, data);
    }
}
