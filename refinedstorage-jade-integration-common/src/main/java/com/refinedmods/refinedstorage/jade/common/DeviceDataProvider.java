package com.refinedmods.refinedstorage.jade.common;

import com.refinedmods.refinedstorage.api.network.impl.node.AbstractNetworkNode;
import com.refinedmods.refinedstorage.api.network.node.container.NetworkNodeContainer;
import com.refinedmods.refinedstorage.common.api.configurationcard.ConfigurationCardTarget;
import com.refinedmods.refinedstorage.common.api.support.network.AbstractNetworkNodeContainerBlockEntity;

import java.util.List;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.StreamServerDataProvider;

class DeviceDataProvider implements StreamServerDataProvider<BlockAccessor, DeviceData> {
    static final DeviceDataProvider INSTANCE = new DeviceDataProvider();

    private static final Identifier ID = Common.createIdentifier("device");

    private DeviceDataProvider() {
    }

    @Override
    @Nullable
    public DeviceData streamData(final BlockAccessor accessor) {
        if (!(accessor.getBlockEntity() instanceof AbstractNetworkNodeContainerBlockEntity<?> blockEntity)) {
            return null;
        }
        boolean hasNode = false;
        boolean active = false;
        long energyUsage = 0;
        for (final NetworkNodeContainer container : blockEntity.getContainerProvider().getContainers()) {
            if (container.getNode() instanceof AbstractNetworkNode node) {
                hasNode = true;
                active |= node.isActive();
                energyUsage += node.getEnergyUsage();
            }
        }
        if (!hasNode) {
            return null;
        }
        final List<ItemStack> upgrades = blockEntity instanceof ConfigurationCardTarget target
            ? target.getUpgrades()
            : List.of();
        return new DeviceData(active, energyUsage, upgrades);
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, DeviceData> streamCodec() {
        return DeviceData.STREAM_CODEC;
    }

    @Override
    public Identifier getUid() {
        return ID;
    }
}
