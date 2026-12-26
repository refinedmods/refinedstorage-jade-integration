package com.refinedmods.refinedstorage.jade.common;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;

public final class Common {
    public static final String MOD_ID = "refinedstorage_jade_integration";

    private Common() {
    }

    public static Identifier createIdentifier(final String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static MutableComponent createTranslation(final String category,
                                                     final String value,
                                                     final Object... args) {
        return Component.translatable(category + "." + MOD_ID + "." + value, args);
    }
}
