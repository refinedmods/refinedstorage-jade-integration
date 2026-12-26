package com.refinedmods.refinedstorage.jade.common;

import com.refinedmods.refinedstorage.common.api.support.network.AbstractNetworkNodeContainerBlockEntity;

import net.minecraft.world.level.block.Block;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class RefinedStorageJadePlugin implements IWailaPlugin {
    @Override
    public void register(final IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(
            DeviceDataProvider.INSTANCE,
            AbstractNetworkNodeContainerBlockEntity.class
        );
    }

    @Override
    public void registerClient(final IWailaClientRegistration registration) {
        registration.registerBlockComponent(ActiveComponentProvider.INSTANCE, Block.class);
        registration.registerBlockComponent(EnergyUsageComponentProvider.INSTANCE, Block.class);
        registration.registerBlockComponent(UpgradesComponentProvider.INSTANCE, Block.class);
    }
}
