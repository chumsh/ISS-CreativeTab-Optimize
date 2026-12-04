package com.chunshui.phit.iss_creativetab_fix;

import com.chunshui.phit.iss_creativetab_fix.events.JsonClientSyncComplete;
import com.chunshui.phit.iss_creativetab_fix.utils.GetComponent;
import com.chunshui.phit.iss_creativetab_fix.utils.Resources;
import com.chunshui.phit.iss_creativetab_fix.utils.SectionAnimatedWithBackground;
import com.chunshui.phit.iss_creativetab_fix.utils.SpellDataGen;
import io.redspace.ironsspellbooks.IronsSpellbooks;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.api.spells.SchoolType;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.registries.CreativeTabRegistry;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.mcexpanded.fancytabsections.FancyTabSections;
import net.mcexpanded.fancytabsections.Section.Section;
import net.mcexpanded.fancytabsections.Section.SectionTextured;
import net.minecraft.client.Minecraft;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;

import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.chunshui.phit.iss_creativetab_fix.utils.SpellDataGen.FILE;

@EventBusSubscriber(modid = PhiTsISSCreativeTabOptimize.MODID)
public class CreativeFix {
    @SubscribeEvent
    public static void configGen(FMLLoadCompleteEvent event) {
        event.enqueueWork(() -> {
            if (Files.exists(FILE) && !Config.UPDATE_SPELL.get()) return;
            List<AbstractSpell> spells = SpellRegistry.getEnabledSpells();
            Map<String, List<String>> map = new HashMap<>();
            spells.forEach(spell -> {
                String path = "default_section";
                map.computeIfAbsent(path, key -> new ArrayList<>()).add(spell.getSpellId());
            });
            SpellDataGen.generate(map);
        });
    }

    @SubscribeEvent
    public static void onModifyConfig (JsonClientSyncComplete event) {
        if (FMLEnvironment.dist != Dist.CLIENT) return;
        FancyTabSections.getSections(CreativeTabRegistry.SCROLLS_TAB.get()).clear();
        if (Config.USE_CUSTOM_CATEGORY.get()) {
            NonNullList<String> names = SpellDataGen.decodeForSectionName();
            if (names != null) {
                names.forEach(name -> {
                    NonNullList<ItemStack> stacks = NonNullList.create();
                    NonNullList<AbstractSpell> spells = SpellDataGen.decodeForSpell(name);
                    if (spells == null) return;
                    spells.forEach(spell -> {
                        for (int i = spell.getMinLevel(); i <= spell.getMaxLevel(); i++) {
                            var itemstack = new ItemStack(ItemRegistry.SCROLL.get());
                            ISpellContainer.createScrollContainer(spell, i, itemstack);
                            stacks.add(itemstack);
                        }
                    });
                    SectionTextured section = construct(name).add(stacks);
                     if (Minecraft.getInstance().level != null) {
                        section.items().resolveStacks(Minecraft.getInstance().level.registryAccess());
                    }
                    FancyTabSections.addSection(IronsSpellbooks.id("spellbook_scrolls"), section);
                });
            }
        } SpellRegistry.getEnabledSpells().forEach(spell -> {
            NonNullList<ItemStack> itemStacks = NonNullList.create();
            for (int i = spell.getMinLevel(); i <= spell.getMaxLevel(); i++) {
                var itemstack = new ItemStack(ItemRegistry.SCROLL.get());
                ISpellContainer.createScrollContainer(spell, i, itemstack);
                itemStacks.add(itemstack);
            }
            Section<?> section = getSection(spell.getSchoolType());
            if (section == null) construct(spell.getSchoolType()).add(itemStacks);
            else section.add(itemStacks);
        });
        FancyTabSections.getSections(CreativeTabRegistry.SCROLLS_TAB.get()).forEach(section -> {
            if (Minecraft.getInstance().level != null) {
                section.items().resolveStacks(Minecraft.getInstance().level.registryAccess());
            }
        });
    }

    public static Section<?> construct(SchoolType schoolType) {
        Section<?> origin = getSection(schoolType);
        if (origin != null) return origin;
        SectionAnimatedWithBackground section = new SectionAnimatedWithBackground(PhiTsISSCreativeTabOptimize.id(schoolType.getId().getPath()), Resources.BACKGROUND, Resources.FOREGROUND, schoolType.getTargetingColor())
                .setFrames(50)
                .setFrameTimeInMS(70)
                .setTitle(schoolType.getDisplayName())
                .setTextColor(Utils.packRGB(schoolType.getTargetingColor()))
                .setRenderTitle(true)
                .setCentered(true);
        FancyTabSections.addSection(IronsSpellbooks.id("spellbook_scrolls"), section);
        return section;
    }

    public static SectionTextured construct(String name) {
        return new SectionTextured(PhiTsISSCreativeTabOptimize.id(String.valueOf(name.hashCode())))
                .setTitle(Config.USE_I18N.get() ? GetComponent.getTranslation(name) : Component.literal(name))
                .setTextureRaw(Resources.BACKGROUND)
                .setRenderTitle(true)
                .setCentered(true);
    }

    private static Section<?> getSection(SchoolType schoolType) {
        return FancyTabSections.getSection(PhiTsISSCreativeTabOptimize.id(schoolType.getId().getPath()));
    }


}
