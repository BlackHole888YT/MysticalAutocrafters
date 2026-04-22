package org.blackhole.events;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.blackhole.BaseACBlockEntity;
import org.blackhole.ModBlockEntities;

@EventBusSubscriber
public class ModEvents {
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.INFERIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.PRUDENTIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.TERTIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.IMPERIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.SUPREMIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.INSANIUM_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                ModBlockEntities.AWAKENED_AC_BE.get(),
                (blockEntity, side) -> {
                    BaseACBlockEntity be = (BaseACBlockEntity) blockEntity;
                    return be.energy;
                }
        );
    }
}
