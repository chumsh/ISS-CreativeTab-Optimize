package com.chunshui.phit.iss_creativetab_fix.utils;

import net.minecraft.network.chat.Component;

public class GetComponent {
    public static Component getTranslation (String name) {
        return Component.translatable("translation.iss_creativetab_fix." + name);
    }
}
