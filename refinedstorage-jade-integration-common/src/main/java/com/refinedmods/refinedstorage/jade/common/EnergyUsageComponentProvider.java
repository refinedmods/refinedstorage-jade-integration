package com.refinedmods.refinedstorage.jade.common;

import com.refinedmods.refinedstorage.common.api.RefinedStorageApi;

import snownee.jade.api.ITooltip;

import static com.refinedmods.refinedstorage.common.util.IdentifierUtil.format;
import static com.refinedmods.refinedstorage.jade.common.Common.createTranslation;

class EnergyUsageComponentProvider extends AbstractDeviceComponentProvider {
    static final EnergyUsageComponentProvider INSTANCE = new EnergyUsageComponentProvider();

    private EnergyUsageComponentProvider() {
        super("energy_usage", 1);
    }

    @Override
    protected void appendTooltip(final ITooltip tooltip, final DeviceData data) {
        if (!RefinedStorageApi.INSTANCE.isEnergyRequired()) {
            return;
        }
        tooltip.add(createTranslation("jade", "energy_usage", format(data.energyUsage())));
    }
}
