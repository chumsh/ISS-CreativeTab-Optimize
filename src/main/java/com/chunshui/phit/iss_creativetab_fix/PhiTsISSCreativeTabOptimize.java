package com.chunshui.phit.iss_creativetab_fix;

import com.chunshui.phit.iss_creativetab_fix.config.Config;
import com.mojang.logging.LogUtils;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;


@Mod(PhiTsISSCreativeTabOptimize.MODID)
public class PhiTsISSCreativeTabOptimize
{
    public static final String MODID = "iss_creativetab_fix";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation id(String id) {
        return ResourceLocation.fromNamespaceAndPath(PhiTsISSCreativeTabOptimize.MODID, id);
    }

    public PhiTsISSCreativeTabOptimize(FMLJavaModLoadingContext context) {
        context.registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(
                        (client, parent) -> AutoConfig.getConfigScreen(Config.class, parent).get()
                )
        );
        MinecraftForge.EVENT_BUS.register(this);
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(CreativeFix::configGen);
        AutoConfig.register(Config.class, Toml4jConfigSerializer::new);
    }

}
