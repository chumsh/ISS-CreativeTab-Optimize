package com.chunshui.phit.iss_creativetab_fix.mixin;

import com.chunshui.phit.iss_creativetab_fix.events.JsonClientSyncComplete;
import io.redspace.ironsspellbooks.api.config.SpellConfigManager;
import io.redspace.ironsspellbooks.network.SyncJsonConfigPacket;
import net.minecraftforge.common.MinecraftForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpellConfigManager.class)
public class HandleClientSyncMixin {
    @Inject(method = "handleClientSync", at = @At("HEAD"), remap = false)
    private void iSS_CreativeTab_Fix$handle(SyncJsonConfigPacket packet, CallbackInfo ci) {
        MinecraftForge.EVENT_BUS.post(new JsonClientSyncComplete());
    }


}
