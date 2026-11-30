package com.chunshui.phit.iss_creativetab_fix.mixin;

import com.chunshui.phit.iss_creativetab_fix.events.JsonClientSyncComplete;
import com.google.gson.JsonElement;
import io.redspace.ironsspellbooks.api.config.SpellConfigManager;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.NeoForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(SpellConfigManager.class)
public class HandleClientSyncMixin {
    @Inject(method = "buildConfigManager", at = @At("RETURN"))
    private void iSS_CreativeTab_Fix$handle(Map<ResourceLocation, JsonElement> configEntries, boolean applyGlobalConfig, CallbackInfoReturnable<Boolean> cir) {
        NeoForge.EVENT_BUS.post(new JsonClientSyncComplete());
    }
}
