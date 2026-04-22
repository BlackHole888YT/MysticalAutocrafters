package org.blackhole.gui;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

import javax.annotation.Nullable;

public class BaseACMenu extends AbstractContainerMenu {

    private final IItemHandler blockInventory;
    private final ContainerData data; // Для синхронизации энергии и прогресса

    public BaseACMenu(@Nullable MenuType<?> type, int containerId, Inventory playerInv, IItemHandler blockInv, ContainerData data) {
        super(type, containerId);
        this.blockInventory = blockInv;
        this.data = data;

        // Координаты центрального "креста" (Настраивай под свою картинку GUI)
        int centerX = 53;
        int centerY = 47;

        // --- 1. ДОБАВЛЯЕМ СЛОТЫ КРЕСТОМ ---
        // Центр (Кристалл) - Индекс 4
        this.addSlot(new CrystalSlot(blockInv, 4, centerX + 3, centerY + 1));
        // Верх - Индекс 1
        this.addSlot(new EssenceSlot(blockInv, 1, centerX + 3, centerY - 20));
        // Низ - Индекс 7
        this.addSlot(new EssenceSlot(blockInv, 7, centerX + 3, centerY + 22));
        // Лево - Индекс 3
        this.addSlot(new EssenceSlot(blockInv, 3, centerX - 18, centerY + 1));
        // Право - Индекс 5
        this.addSlot(new EssenceSlot(blockInv, 5, centerX + 24, centerY + 1));

        // --- 2. СЛОТ ВЫВОДА --- (Индекс 9)
        this.addSlot(new OutputSlot(blockInv, 9, centerX + 90, centerY + 1));

        // --- 3. СЛОТЫ УЛУЧШЕНИЙ --- (Индексы 10, 11, 12)
        // 90 - (16 + 5 + 8) | 90 - (16 + 5) - 8
//        this.addSlot(new SlotItemHandler(blockInv, 10, centerX + 90 - (16 + 5) - 10, centerY + 1 + 32 + 5));
//        this.addSlot(new SlotItemHandler(blockInv, 11, centerX + 90 - 10, centerY + 1 + 32 + 5));
//        this.addSlot(new SlotItemHandler(blockInv, 12, centerX + 90 + (16 + 5) - 10, centerY + 1 + 32 + 5));

        // --- 4. ИНВЕНТАРЬ ИГРОКА ---
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(playerInv, j + i * 9 + 9, 8 + j * 18, 28 + 84 + i * 18));
            }
        }
        for (int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInv, k, 8 + k * 18, 142 + 28));
        }

        this.addDataSlots(data); // Запускаем синхронизацию энергии
    }

    // Геттеры для рендера GUI (чтобы нарисовать полоски)
    // Измени эти методы в BaseACMenu:

    public int getEnergy() {
        return (this.data.get(1) << 16) | (this.data.get(0) & 0xFFFF);
    }

    public int getMaxEnergy() {
        int lower = this.data.get(2) & 0xFFFF;
        int upper = this.data.get(3) & 0xFFFF;
        return (upper << 16) | lower;
    }

    public int getProgress() {
        return this.data.get(4);
    }

    public int getMaxProgress() {
        return this.data.get(5);
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    // --- УМНЫЙ SHIFT-CLICK ---
    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stackInSlot = slot.getItem();
            itemstack = stackInSlot.copy();

            // ВАЖНО: У тебя сейчас 6 слотов механизма (1 кристалл, 4 эссенции, 1 выход).
            // Если добавишь 3 слота апгрейдов, поменяй это число на 9!
            int machineSlots = 6;

            int playerInvStart = machineSlots;           // 6
            int playerInvEnd = machineSlots + 36;        // 42 (36 слотов игрока)

            if (index < machineSlots) {
                // 1. Shift-Click ИЗ МЕХАНИЗМА -> В ИНВЕНТАРЬ ИГРОКА
                // Перемещаем в слоты с 6 по 41
                if (!this.moveItemStackTo(stackInSlot, playerInvStart, playerInvEnd, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                // 2. Shift-Click ИЗ ИНВЕНТАРЯ -> В МЕХАНИЗМ
                String path = BuiltInRegistries.ITEM.getKey(stackInSlot.getItem()).getPath();

                if (path.endsWith("_crystal")) {
                    // Кристаллы летят строго в слот №0 (Центр)
                    // (0 - старт, 1 - конец(не включительно))
                    if (!this.moveItemStackTo(stackInSlot, 0, 1, false)) return ItemStack.EMPTY;
                }
                else if (path.endsWith("_essence")) {
                    // Эссенции летят в слоты № 1, 2, 3, 4 (Бока)
                    if (!this.moveItemStackTo(stackInSlot, 1, 5, false)) return ItemStack.EMPTY;
                }
                // Когда добавишь предметы апгрейдов, раскомментируй это:
                // else if (path.endsWith("_upgrade")) {
                //     if (!this.moveItemStackTo(stackInSlot, 6, 9, false)) return ItemStack.EMPTY;
                // }
                else {
                    // Если это земля, меч или другой мусор - оставляем в инвентаре игрока
                    return ItemStack.EMPTY;
                }
            }

            if (stackInSlot.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stackInSlot.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, stackInSlot);
        }
        return itemstack;
    }
}
