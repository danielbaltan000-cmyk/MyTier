package com.example.mytier;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class TierData {
    public static final String[] MODES = {"Vanilla", "Sword", "Axe", "Pot", "NethOP", "SMP", "UHC", "Mace"};
    public static final String[] TIERS = {"LT5", "HT5", "LT4", "HT4", "LT3", "HT3", "LT2", "HT2", "LT1", "HT1"};
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("mytier.properties");
    private static final Properties DATA = new Properties();

    static {
        if (Files.exists(FILE)) {
            try (Reader r = Files.newBufferedReader(FILE)) { DATA.load(r); }
            catch (IOException e) { e.printStackTrace(); }
        }
    }

    /** Icon glyphs U+E901 onward, in MODES order (see assets/minecraft/font/default.json). */
    public static String icon(String mode) {
        int i = Arrays.asList(MODES).indexOf(mode);
        return i < 0 ? "" : String.valueOf((char) (0xE901 + i));
    }

    public static String tier(String mode) { return DATA.getProperty("tier." + mode); }
    public static String active() { return DATA.getProperty("active", ""); }

    /** A null tier clears that gamemode. The last picked gamemode is the one shown. */
    public static void set(String mode, String tier) {
        if (tier == null) {
            DATA.remove("tier." + mode);
            if (mode.equals(active())) DATA.remove("active");
        } else {
            DATA.setProperty("tier." + mode, tier);
            DATA.setProperty("active", mode);
        }
        try (Writer w = Files.newBufferedWriter(FILE)) { DATA.store(w, "My Tier Tag"); }
        catch (IOException e) { e.printStackTrace(); }
    }

    public static boolean isMe(UUID id) {
        Minecraft mc = Minecraft.getInstance();
        return mc.player != null && mc.player.getUUID().equals(id);
    }

    public static Component tag(Component name) {
        String mode = active();
        String tier = tier(mode);
        if (tier == null) return name;
        ChatFormatting color = switch (tier.charAt(2)) {
            case '1' -> ChatFormatting.GOLD;
            case '2' -> ChatFormatting.LIGHT_PURPLE;
            case '3' -> ChatFormatting.RED;
            case '4' -> ChatFormatting.GREEN;
            default -> ChatFormatting.GRAY;
        };
        return Component.empty()
                .append(Component.literal(icon(mode) + " ").withStyle(ChatFormatting.WHITE))
                .append(Component.literal(tier).withStyle(color))
                .append(Component.literal(" | ").withStyle(ChatFormatting.DARK_GRAY))
                .append(name);
    }
}
