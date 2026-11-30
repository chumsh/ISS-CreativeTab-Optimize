package com.chunshui.phit.iss_creativetab_fix;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue USE_CUSTOM_CATEGORY = BUILDER
            .translation("iss_creativetab_fix.configuration.use_custom_category")
            .comment()
            .define("use_custom_category", false);


    static final ModConfigSpec SPEC = BUILDER.build();
}
