package org.blackhole;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.ItemStackHandler;

public abstract class BaseACBlockEntity extends BlockEntity implements MenuProvider {

    // --- НАЗВАНИЯ И АЙДИ МОДОВ ---
    protected static final String MA_MODID = "mysticalagriculture:";
    protected static final String MATC_MODID = "matc:";
    protected static final String MAAD_MODID = "mysticalagradditions:";
    protected static final String CRYSTAL = "_crystal";
    protected static final String ESSENCE = "_essence";

    protected static final String INFERIUM = "inferium";
    protected static final String PRUDENTIUM = "prudentium";
    protected static final String TERTIUM = "tertium";
    protected static final String IMPERIUM = "imperium";
    protected static final String SUPREMIUM = "supremium";
    protected static final String INSANIUM = "insanium";

    protected static final String INFERIUM_ESSENCE = MA_MODID + INFERIUM + ESSENCE;
    protected static final String PRUDENTIUM_ESSENCE = MA_MODID + PRUDENTIUM + ESSENCE;
    protected static final String TERTIUM_ESSENCE = MA_MODID + TERTIUM + ESSENCE;
    protected static final String IMPERIUM_ESSENCE = MA_MODID + IMPERIUM + ESSENCE;
    protected static final String SUPREMIUM_ESSENCE = MA_MODID + SUPREMIUM + ESSENCE;
    protected static final String INSANIUM_ESSENCE = MAAD_MODID + INSANIUM + ESSENCE;

    protected static final String INFERIUM_CRYSTAL = MATC_MODID + INFERIUM + CRYSTAL;
    protected static final String PRUDENTIUM_CRYSTAL = MATC_MODID + PRUDENTIUM + CRYSTAL;
    protected static final String TERTIUM_CRYSTAL = MATC_MODID + TERTIUM + CRYSTAL;
    protected static final String IMPERIUM_CRYSTAL = MATC_MODID + IMPERIUM + CRYSTAL;
    protected static final String SUPREMIUM_CRYSTAL = MATC_MODID + SUPREMIUM + CRYSTAL;

    protected static final String MASTER_CRYSTAL = MA_MODID + "master_infusion" + CRYSTAL;

    protected static final String[][] RECIPES = {
            {INFERIUM_ESSENCE, PRUDENTIUM_ESSENCE, INFERIUM_CRYSTAL},
            {PRUDENTIUM_ESSENCE, TERTIUM_ESSENCE, PRUDENTIUM_CRYSTAL},
            {TERTIUM_ESSENCE, IMPERIUM_ESSENCE, TERTIUM_CRYSTAL},
            {IMPERIUM_ESSENCE, SUPREMIUM_ESSENCE, IMPERIUM_CRYSTAL},
            {SUPREMIUM_ESSENCE, INSANIUM_ESSENCE, SUPREMIUM_CRYSTAL}
    };

    // --- ОБЩИЕ ХРАНИЛИЩА ---
    // Энергия (Емкость 2кк, Вход 50к за тик)
    public final EnergyStorage energy = new EnergyStorage(2000000, 50000, 50000);
    public int progress = 0;

    // Увеличили размер инвентаря до 13 (9-выход, 10,11,12 - улучшения)
    public final ItemStackHandler inventory = new ItemStackHandler(13) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }
    };

    // --- СИНХРОНИЗАЦИЯ ДЛЯ ЭКРАНА (Energy Bar & Progress Bar) ---
    public final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                // Разрезаем текущую энергию на 2 части (нижние и верхние 16 бит)
                case 0 -> energy.getEnergyStored() & 0xFFFF;
                case 1 -> (energy.getEnergyStored() >> 16) & 0xFFFF;
                // То же самое для максимальной энергии
                case 2 -> energy.getMaxEnergyStored() & 0xFFFF;
                case 3 -> (energy.getMaxEnergyStored() >> 16) & 0xFFFF;
                // Прогресс маленький, его резать не надо
                case 4 -> progress;
                case 5 -> getCraftTime();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == 4) progress = value;
        }

        @Override
        public int getCount() {
            return 6; // Теперь передаем 6 значений вместо 4
        }
    };

    public BaseACBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    // ==========================================
    // МЕТОДЫ ДЛЯ НАСЛЕДНИКОВ (Они задают скорость)
    // ==========================================

    /** Сколько тиков занимает 1 крафт */
    public abstract int getCraftTime();

    /** Сколько FE энергии тратится за 1 тик работы */
    public abstract int getEnergyPerTick();

    // ==========================================
    // ЛОГИКА
    // ==========================================
    private String getItemIdInSlot(int slotNum) {
        ItemStack stack = inventory.getStackInSlot(slotNum);
        if (stack.isEmpty()) return "air";
        return BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
    }

    private boolean isCornersAir() {
        return inventory.getStackInSlot(0).isEmpty() && inventory.getStackInSlot(2).isEmpty() &&
                inventory.getStackInSlot(6).isEmpty() && inventory.getStackInSlot(8).isEmpty();
    }

    private boolean hasRecipeIngredients(String inputEssence, String requiredCrystal) {
        if (!isCornersAir()) return false;
        String center = getItemIdInSlot(4);
        boolean hasCorrectCrystal = center.equals(requiredCrystal) || center.equals(MASTER_CRYSTAL);

        return hasCorrectCrystal &&
                getItemIdInSlot(1).equals(inputEssence) && getItemIdInSlot(3).equals(inputEssence) &&
                getItemIdInSlot(5).equals(inputEssence) && getItemIdInSlot(7).equals(inputEssence);
    }

    private boolean canOutput(String outputEssence) {
        Item outputItem = BuiltInRegistries.ITEM.get(ResourceLocation.parse(outputEssence));
        ItemStack remainder = inventory.insertItem(9, new ItemStack(outputItem, 1), true);
        return remainder.isEmpty();
    }

    public void tick() {
        if (level == null || level.isClientSide) return;
        boolean isWorking = false;

        for (String[] recipe : RECIPES) {
            String inputEssence = recipe[0], outputEssence = recipe[1], requiredCrystal = recipe[2];

            if (hasRecipeIngredients(inputEssence, requiredCrystal) && canOutput(outputEssence) && energy.getEnergyStored() >= getEnergyPerTick()) {
                isWorking = true;
                energy.extractEnergy(getEnergyPerTick(), false);
                progress++;

                setChanged();

                if (progress >= getCraftTime()) {
                    craftItem(outputEssence);
                    progress = 0;
                }
                break;
            }
        }
        if (isWorking || progress > 0) {
            if (this.level.getGameTime() % 20 == 0) {
                setChanged(); // Заставляем блок синхронизироваться раз в секунду во время работы
            }
        }
    }

    private void craftItem(String outputEssence) {
        inventory.getStackInSlot(1).shrink(1);
        inventory.getStackInSlot(3).shrink(1);
        inventory.getStackInSlot(5).shrink(1);
        inventory.getStackInSlot(7).shrink(1);

        ItemStack crystal = inventory.getStackInSlot(4);
        if (!getItemIdInSlot(4).equals(MASTER_CRYSTAL)) {
            crystal.setDamageValue(crystal.getDamageValue() + 1);
            if (crystal.getDamageValue() >= crystal.getMaxDamage()) crystal.shrink(1);
        }

        Item outputItem = BuiltInRegistries.ITEM.get(ResourceLocation.parse(outputEssence));
        inventory.insertItem(9, new ItemStack(outputItem, 1), false);
    }


    // Сохранение
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putInt("Energy", energy.getEnergyStored());
        tag.putInt("Progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        if (tag.contains("Energy")) energy.receiveEnergy(tag.getInt("Energy"), false);
        if (tag.contains("Progress")) progress = tag.getInt("Progress");
    }
}