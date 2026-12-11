package com.loneig.gtrh.module.structurerework;

import net.minecraft.item.ItemStack;

import com.loneig.gtrh.module.disassembler.ReversedRecipeRegistry;

import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.util.GTModHandler;
import gtPlusPlus.core.material.MaterialsAlloy;

final class LegacyControllerRecipes {

    private LegacyControllerRecipes() {}

    static void centrifuge(ItemStack output) {
        craft(
            output,
            "EFE",
            "CDC",
            "ABA",
            'A',
            "circuitData",
            'B',
            OrePrefixes.pipeHuge.get(Materials.StainlessSteel),
            'C',
            MaterialsAlloy.MARAGING250.getPlate(1),
            'D',
            ItemList.Machine_EV_Centrifuge,
            'E',
            MaterialsAlloy.INCONEL_792.getPlate(1),
            'F',
            ItemList.Casing_EV);
        registerPair(ItemList.IndustrialCentrifuge, output);
    }

    static void mixer(ItemStack output) {
        craft(
            output,
            "PCP",
            "ZMZ",
            "PCP",
            'P',
            MaterialsAlloy.STABALLOY.getPlate(1),
            'C',
            "circuitElite",
            'Z',
            MaterialsAlloy.ZIRCONIUM_CARBIDE.getPlate(1),
            'M',
            ItemList.Machine_IV_Mixer);
        registerPair(ItemList.IndustrialMixer, output);
    }

    static void sifter(ItemStack output) {
        craft(
            output,
            "PWP",
            "CMC",
            "PWP",
            'P',
            MaterialsAlloy.EGLIN_STEEL.getPlate(1),
            'C',
            "circuitAdvanced",
            'W',
            OrePrefixes.cableGt04.get(Materials.Gold),
            'M',
            ItemList.Machine_HV_Sifter);
        registerPair(ItemList.LargeSifter, output);
    }

    static void washer(ItemStack output) {
        craft(
            output,
            "PAP",
            "TCT",
            "PBP",
            'P',
            MaterialsAlloy.LEAGRISIUM.getPlate(1),
            'A',
            ItemList.Machine_EV_OreWasher,
            'T',
            MaterialsAlloy.TALONITE.getPlate(1),
            'C',
            "circuitData",
            'B',
            ItemList.Machine_EV_ChemicalBath);
        convert(ItemList.OreWashingPlant.get(1), output);
        convert(ItemList.IndustrialChemicalBath.get(1), output);
        craft(ItemList.OreWashingPlant.get(1), "C  ", "   ", "   ", 'C', output);
        craft(ItemList.IndustrialChemicalBath.get(1), " C ", "   ", "   ", 'C', output);
    }

    static void cutter(ItemStack output) {
        craft(
            output,
            "PCP",
            "WMW",
            "PCP",
            'P',
            MaterialsAlloy.MARAGING300.getPlate(1),
            'C',
            "circuitData",
            'W',
            OrePrefixes.wireFine.get(Materials.Platinum),
            'M',
            ItemList.Machine_IV_Cutter);
        registerPair(ItemList.IndustrialCuttingMachine, output);
    }

    private static void craft(ItemStack output, Object... inputs) {
        GTModHandler.addCraftingRecipe(
            output,
            GTModHandler.RecipeBits.BUFFERED | GTModHandler.RecipeBits.DO_NOT_CHECK_FOR_COLLISIONS
                | ReversedRecipeRegistry.SKIP_DISASSEMBLY,
            inputs);
    }

    static void reactor(ItemStack output) {
        registerPair(ItemList.LargeNaquadahReactor, output);
    }

    static void flotation(ItemStack output) {
        registerPair(ItemList.FlotationCell, output);
    }

    static void hammer(ItemStack output) {
        registerPair(ItemList.IndustrialForgeHammer, output);
    }

    static void registerPair(ItemList reworked, ItemStack legacy) {
        convert(reworked.get(1), legacy);
        convert(legacy, reworked.get(1));
    }

    private static void convert(ItemStack input, ItemStack output) {
        GTModHandler.addShapelessCraftingRecipe(
            output,
            GTModHandler.RecipeBits.BUFFERED | GTModHandler.RecipeBits.DO_NOT_CHECK_FOR_COLLISIONS
                | ReversedRecipeRegistry.SKIP_DISASSEMBLY,
            new Object[] { input });
    }
}
