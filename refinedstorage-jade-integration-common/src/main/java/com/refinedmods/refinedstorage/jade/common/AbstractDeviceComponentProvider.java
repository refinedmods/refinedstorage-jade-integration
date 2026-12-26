package com.refinedmods.refinedstorage.jade.common;

import com.refinedmods.refinedstorage.common.api.support.network.AbstractNetworkNodeContainerBlockEntity;

import net.minecraft.resources.Identifier;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.TooltipPosition;
import snownee.jade.api.config.IPluginConfig;

abstract class AbstractDeviceComponentProvider implements IBlockComponentProvider {
    private final Identifier id;
    private final int priority;

    protected AbstractDeviceComponentProvider(final String id, final int priority) {
        this.id = Common.createIdentifier(id);
        this.priority = priority;
    }

    @Override
    public void appendTooltip(final ITooltip tooltip, final BlockAccessor accessor, final IPluginConfig config) {
        if (!(accessor.getBlockEntity() instanceof AbstractNetworkNodeContainerBlockEntity<?>)) {
            return;
        }
        DeviceDataProvider.INSTANCE.decodeFromData(accessor).ifPresent(data -> appendTooltip(tooltip, data));
    }

    protected abstract void appendTooltip(ITooltip tooltip, DeviceData data);

    @Override
    public Identifier getUid() {
        return id;
    }

    @Override
    public int getDefaultPriority() {
        return TooltipPosition.BODY + priority;
    }
}
