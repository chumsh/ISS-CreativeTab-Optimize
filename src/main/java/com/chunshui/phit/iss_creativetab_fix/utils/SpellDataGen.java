package com.chunshui.phit.iss_creativetab_fix.utils;

import com.chunshui.phit.iss_creativetab_fix.PhiTsISSCreativeTabOptimize;
import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraft.core.NonNullList;
import net.minecraftforge.fml.loading.FMLPaths;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class SpellDataGen {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private static final Path FILE = FMLPaths.CONFIGDIR.get()
            .resolve(PhiTsISSCreativeTabOptimize.MODID)
            .resolve("modifier.json");

   static Type type = new TypeToken<Map<String, List<String>>>() {}.getType();

    public static void generate (Map<String, List<String>> result) {
        try {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, GSON.toJson(result));
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to encode spell data!",
                    e
            );
        }
    }
    public static NonNullList<String> decodeForSectionName() {
        try {
            if (!Files.exists(FILE)) return null;
            String json = Files.readString(FILE);
            Map<String, List<String>> map = GSON.fromJson(json, type);
            if (map == null) return null;
            NonNullList<String> names = NonNullList.create();

            map.forEach((name, list) -> names.add(name));
            return names;
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to decodeForSpell spell data!",
                    e
            );
        }
    }


    public static NonNullList<AbstractSpell> decodeForSpell(String name){
        try {
            if (!Files.exists(FILE)) return null;
            String json = Files.readString(FILE);
            Map<String, List<String>> map = GSON.fromJson(json, type);
            if (map == null) return null;
            NonNullList<AbstractSpell> spells = NonNullList.create();
            List<String> list = map.get(name);
            if (list == null) return null;
            list.forEach(id -> spells.add(SpellRegistry.getSpell(id)));
            return spells;
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to decodeForSpell spell data!",
                    e
            );
        }

    }
}
