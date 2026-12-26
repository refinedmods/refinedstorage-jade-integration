package com.refinedmods.refinedstorage.jade.common;

import net.minecraft.network.chat.Component;
import snownee.jade.api.ITooltip;
import snownee.jade.api.ui.JadeUI;

import static com.refinedmods.refinedstorage.jade.common.Common.createTranslation;

class UpgradesComponentProvider extends AbstractDeviceComponentProvider {
    static final UpgradesComponentProvider INSTANCE = new UpgradesComponentProvider();

    private static final Component UPGRADES = createTranslation("jade", "upgrades");

    private UpgradesComponentProvider() {
        super("upgrades", 2);
    }

    @Override
    protected void appendTooltip(final ITooltip tooltip, final DeviceData data) {
        if (data.upgrades().isEmpty()) {
            return;
        }
        tooltip.add(UPGRADES);
        tooltip.add(data.upgrades().stream().map(JadeUI::smallItem).toList());
    }
}
