package com.refinedmods.refinedstorage.jade.common;

import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

record DeviceData(boolean active, long energyUsage, List<ItemStack> upgrades) {
    static final StreamCodec<RegistryFriendlyByteBuf, DeviceData> STREAM_CODEC = StreamCodec.composite(
        ByteBufCodecs.BOOL, DeviceData::active,
        ByteBufCodecs.VAR_LONG, DeviceData::energyUsage,
        ItemStack.STREAM_CODEC.apply(ByteBufCodecs.list()), DeviceData::upgrades,
        DeviceData::new
    );

    DeviceData {
        upgrades = List.copyOf(upgrades);
    }
}
