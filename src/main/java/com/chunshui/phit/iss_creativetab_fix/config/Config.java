package com.chunshui.phit.iss_creativetab_fix.config;

import com.chunshui.phit.iss_creativetab_fix.PhiTsISSCreativeTabOptimize;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@me.shedaniel.autoconfig.annotation.Config(name = PhiTsISSCreativeTabOptimize.MODID)
public class Config implements ConfigData {
    @ConfigEntry.Category("use_custom_category")
    @ConfigEntry.Gui.Tooltip
    public boolean use_custom_category = false;
}
