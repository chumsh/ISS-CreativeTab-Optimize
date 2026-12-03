package com.chunshui.phit.iss_creativetab_fix;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue USE_CUSTOM_CATEGORY = BUILDER
            .translation("iss_creativetab_fix.configuration.use_custom_category")
            .comment()
            .define("use_custom_category", false);

    public static final ModConfigSpec.BooleanValue UPDATE_SPELL = BUILDER
            .translation("iss_creativetab_fix.configuration.update_spell")
            .comment()
            .define("update_spell", false);

    public static final ModConfigSpec.BooleanValue USE_I18N = BUILDER
            .translation("iss_creativetab_fix.configuration.use_i18n")
            .comment()
            .define("use_i18n", false);


    static final ModConfigSpec SPEC = BUILDER.build();
}
