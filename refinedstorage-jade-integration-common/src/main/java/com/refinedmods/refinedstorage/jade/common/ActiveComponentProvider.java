package com.refinedmods.refinedstorage.jade.common;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import snownee.jade.api.ITooltip;

import static com.refinedmods.refinedstorage.jade.common.Common.createTranslation;

class ActiveComponentProvider extends AbstractDeviceComponentProvider {
    static final ActiveComponentProvider INSTANCE = new ActiveComponentProvider();

    private static final Component ACTIVE = createTranslation("jade", "active").withStyle(ChatFormatting.GREEN);
    private static final Component INACTIVE = createTranslation("jade", "inactive").withStyle(ChatFormatting.RED);

    private ActiveComponentProvider() {
        super("active", 0);
    }

    @Override
    protected void appendTooltip(final ITooltip tooltip, final DeviceData data) {
        tooltip.add(data.active() ? ACTIVE : INACTIVE);
    }
}
