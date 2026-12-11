package com.loneig.gtrh;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraftforge.common.config.Configuration;

public class Config {

    public static final String[] MODULES = { "disassembler", "unbreakable_lightning_rod", "infinity_storage_me_hatches",
        "steam_output_bus_auto_output", "indium_comb_processing", "qft_waterline", "processing_array",
        "processing_center", "bec_no_nerf", "eec_staballoy_no_nerf", "unstable_ingot_shift_craft",
        "structurerework_multiblocks" };

    private static final Map<String, Boolean> MODULE_STATE = new LinkedHashMap<>();

    public static boolean debug;
    public static int t1MteId = 451;
    public static int t6MteId = 11160;
    public static int processingArrayMteId = 1199;
    public static int processingCenterMteId = 860;

    public static int structurereworkArcId = 12850;
    public static int structurereworkFreezerId = 12851;
    public static int structurereworkBlastId = 12852;

    public static int structurereworkCentrifugeId = 12853;
    public static int structurereworkMixerId = 12854;
    public static int structurereworkSifterId = 12855;
    public static int structurereworkWasherId = 12856;
    public static int structurereworkCutterId = 12857;
    public static int structurereworkReactorId = 12858;
    public static int structurereworkFlotationId = 12859;
    public static int structurereworkHammerId = 12860;

    public static boolean moduleEnabled(String id) {
        Boolean value = MODULE_STATE.get(id);
        return value == null || value;
    }

    public static void synchronizeConfiguration(File configFile) {
        Configuration configuration = new Configuration(configFile);
        configuration.load();

        for (String id : MODULES) {
            MODULE_STATE.put(id, configuration.getBoolean(id, "modules", true, moduleDescription(id)));
        }

        debug = configuration.getBoolean("debug", Configuration.CATEGORY_GENERAL, false, "Enable debug logging.");
        t1MteId = configuration.getInt("t1MteId", "disassembler", 451, 1, 31995, "First T1-T5 disassembler MTE id.");
        t6MteId = configuration.getInt("t6MteId", "disassembler", 11160, 1, 31993, "First T6-T12 disassembler MTE id.");

        processingArrayMteId = configuration
            .getInt("processingArrayMteId", "processing_array", 1199, 1, 31995, "Processing Array MTE id.");
        processingCenterMteId = configuration
            .getInt("processingCenterMteId", "processing_center", 860, 1, 31995, "Processing Center MTE id.");

        structurereworkArcId = configuration.getInt(
            "structurereworkArcId",
            "structurerework_multiblocks",
            12850,
            1,
            31995,
            "Structure Rework Industrial Arc Furnace MTE id.");
        structurereworkFreezerId = configuration.getInt(
            "structurereworkFreezerId",
            "structurerework_multiblocks",
            12851,
            1,
            31995,
            "Structure Rework Mega Vacuum Freezer MTE id.");
        structurereworkBlastId = configuration.getInt(
            "structurereworkBlastId",
            "structurerework_multiblocks",
            12852,
            1,
            31995,
            "Structure Rework Mega Blast Furnace MTE id.");

        structurereworkCentrifugeId = configuration.getInt(
            "structurereworkCentrifugeId",
            "structurerework_multiblocks",
            12853,
            1,
            31995,
            "Structure Rework Industrial Centrifuge MTE id.");
        structurereworkMixerId = configuration.getInt(
            "structurereworkMixerId",
            "structurerework_multiblocks",
            12854,
            1,
            31995,
            "Structure Rework Industrial Mixer MTE id.");
        structurereworkSifterId = configuration.getInt(
            "structurereworkSifterId",
            "structurerework_multiblocks",
            12855,
            1,
            31995,
            "Structure Rework Industrial Sifter MTE id.");
        structurereworkWasherId = configuration.getInt(
            "structurereworkWasherId",
            "structurerework_multiblocks",
            12856,
            1,
            31995,
            "Structure Rework Industrial Wash Plant MTE id.");
        structurereworkCutterId = configuration.getInt(
            "structurereworkCutterId",
            "structurerework_multiblocks",
            12857,
            1,
            31995,
            "Structure Rework Industrial Cutting Machine MTE id.");
        structurereworkReactorId = configuration.getInt(
            "structurereworkReactorId",
            "structurerework_multiblocks",
            12858,
            1,
            31995,
            "Structure Rework Large Naquadah Reactor MTE id.");
        structurereworkFlotationId = configuration.getInt(
            "structurereworkFlotationId",
            "structurerework_multiblocks",
            12859,
            1,
            31995,
            "Structure Rework Flotation Cell MTE id.");
        structurereworkHammerId = configuration.getInt(
            "structurereworkHammerId",
            "structurerework_multiblocks",
            12860,
            1,
            31995,
            "Structure Rework Industrial Forge Hammer MTE id.");

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    private static String moduleDescription(String id) {
        switch (id) {
            case "disassembler":
                return "Enable disassemblers.";
            case "unbreakable_lightning_rod":
                return "Protect lightning rods from strikes.";
            case "infinity_storage_me_hatches":
                return "Enable infinite ME output storage.";
            case "steam_output_bus_auto_output":
                return "Enable steam bus auto-output.";
            case "indium_comb_processing":
                return "Enable indium comb recipes.";
            case "qft_waterline":
                return "Enable QFT waterline recipes.";
            case "processing_array":
                return "Enable Processing Array.";
            case "processing_center":
                return "Enable Processing Center.";
            case "structurerework_multiblocks":
                return "Register structure rework multiblock controllers and recipes.";
            case "bec_no_nerf":
                return "Restore BEC nerfs and remove the nanite cap.";
            case "eec_staballoy_no_nerf":
                return "Restore Staballoy Construct drops.";
            case "unstable_ingot_shift_craft":
                return "Shift-right-click to craft unstable ingots without an explosion.";
            default:
                return "Enable the " + id + " module.";
        }
    }
}
