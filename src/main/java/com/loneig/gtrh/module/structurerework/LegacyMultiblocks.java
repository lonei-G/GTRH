package com.loneig.gtrh.module.structurerework;

import static gregtech.api.recipe.RecipeMaps.assemblerRecipes;
import static gregtech.api.util.GTRecipeBuilder.HOURS;
import static gregtech.api.util.GTRecipeBuilder.INGOTS;
import static gregtech.api.util.GTRecipeBuilder.MINUTES;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeBuilder.STACKS;

import java.util.function.Consumer;
import java.util.function.IntFunction;

import net.minecraft.item.ItemStack;

import com.loneig.gtrh.Config;
import com.loneig.gtrh.GTRH;
import com.loneig.gtrh.module.disassembler.DisassemblerHelper;
import com.loneig.gtrh.util.GTRHTooltips;

import gregtech.api.GregTechAPI;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.ItemList;
import gregtech.api.enums.Materials;
import gregtech.api.enums.OrePrefixes;
import gregtech.api.enums.TierEU;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.util.GTOreDictUnificator;
import gtPlusPlus.core.material.MaterialsAlloy;
import gtPlusPlus.xmod.gregtech.api.enums.GregtechItemList;

public final class LegacyMultiblocks {

    private LegacyMultiblocks() {}

    public static void init() {
        if (!Config.moduleEnabled("structurerework_multiblocks")) return;
        GregTechAPI.sBeforeGTPostload.add(LegacyMultiblocks::register);
    }

    private static void register() {
        if (Config.enableIndustrialArcFurnace && available(Config.structurereworkArcId)) {
            ItemStack arc = new MTELegacyIndustrialArcFurnace(Config.structurereworkArcId).getStackForm(1);
            GTRHTooltips.addMachineTooltip(arc);
            registerArcRecipes(arc);
            LegacyControllerRecipes.registerPair(ItemList.IndustrialArcFurnace, arc);
        }
        if (Config.enableMegaVacuumFreezer && available(Config.structurereworkFreezerId)) {
            registerMegaRecipe(
                ItemList.Machine_Multi_VacuumFreezer,
                ItemList.EndothermicFridge,
                new MTELegacyMegaVacuumFreezer(Config.structurereworkFreezerId).getStackForm(1));
        }
        if (Config.enableMegaBlastFurnace && available(Config.structurereworkBlastId)) {
            registerMegaRecipe(
                ItemList.Machine_Multi_BlastFurnace,
                ItemList.ExothermicHearth,
                new MTELegacyMegaBlastFurnace(Config.structurereworkBlastId).getStackForm(1));
        }

        register(
            Config.enableIndustrialCentrifuge,
            Config.structurereworkCentrifugeId,
            MTELegacyIndustrialCentrifuge::new,
            LegacyControllerRecipes::centrifuge);
        register(
            Config.enableIndustrialMixer,
            Config.structurereworkMixerId,
            MTELegacyIndustrialMixer::new,
            LegacyControllerRecipes::mixer);
        register(
            Config.enableIndustrialSifter,
            Config.structurereworkSifterId,
            MTELegacyIndustrialSifter::new,
            LegacyControllerRecipes::sifter);
        register(
            Config.enableIndustrialWashPlant,
            Config.structurereworkWasherId,
            MTELegacyIndustrialWashPlant::new,
            LegacyControllerRecipes::washer);
        register(
            Config.enableIndustrialCuttingMachine,
            Config.structurereworkCutterId,
            MTELegacyIndustrialCuttingMachine::new,
            LegacyControllerRecipes::cutter);
        register(
            Config.enableLargeNaquadahReactor,
            Config.structurereworkReactorId,
            MTELegacyLargeNaquadahReactor::new,
            LegacyControllerRecipes::reactor);
        register(
            Config.enableFlotationCell,
            Config.structurereworkFlotationId,
            MTELegacyFlotationCell::new,
            LegacyControllerRecipes::flotation);
        register(
            Config.enableIndustrialForgeHammer,
            Config.structurereworkHammerId,
            MTELegacyIndustrialForgeHammer::new,
            LegacyControllerRecipes::hammer);
    }

    private static void register(boolean enabled, int id, IntFunction<IMetaTileEntity> factory,
        Consumer<ItemStack> recipe) {
        if (!enabled || !available(id)) return;
        ItemStack controller = factory.apply(id)
            .getStackForm(1);
        GTRHTooltips.addMachineTooltip(controller);
        recipe.accept(controller);
    }

    private static boolean available(int id) {
        if (GregTechAPI.METATILEENTITIES[id] == null) return true;
        GTRH.LOG.error("Structure Rework multiblock MTE id {} is occupied, skipping controller and recipes", id);
        return false;
    }

    private static void registerMegaRecipe(ItemList base, ItemList reworked, ItemStack controller) {
        GTRHTooltips.addMachineTooltip(controller);
        LegacyControllerRecipes.registerPair(reworked, controller);
        GTValues.RA.stdBuilder()
            .itemInputs(base.get(64))
            .itemOutputs(controller)
            .fluidInputs(Materials.SolderingAlloy.getMolten(STACKS))
            .duration(HOURS)
            .eut(TierEU.RECIPE_HV)
            .metadata(DisassemblerHelper.SKIP_DISASSEMBLY, true)
            .addTo(assemblerRecipes);
    }

    private static void registerArcRecipes(ItemStack controller) {
        GTValues.RA.stdBuilder()
            .itemInputs(
                GregtechItemList.Casing_Multi_Use.get(1),
                ItemList.Emitter_MV.get(4),
                ItemList.Sensor_MV.get(4),
                ItemList.Electric_Piston_EV.get(2),
                MaterialsAlloy.INCONEL_625.getPlate(4),
                GTOreDictUnificator.get(OrePrefixes.pipeSmall, Materials.TungstenSteel, 1))
            .itemOutputs(GregtechItemList.Casing_Industrial_Arc_Furnace.get(1))
            .fluidInputs(MaterialsAlloy.ARCANITE.getFluidStack(8 * INGOTS))
            .duration(60 * SECONDS)
            .eut(TierEU.RECIPE_IV)
            .addTo(assemblerRecipes);

        GTValues.RA.stdBuilder()
            .itemInputs(
                GregtechItemList.Casing_Industrial_Arc_Furnace.get(1),
                ItemList.Field_Generator_EV.get(2),
                ItemList.Robot_Arm_IV.get(4),
                GregtechItemList.Energy_Core_EV.get(2),
                MaterialsAlloy.ZERON_100.getPlate(8),
                GTOreDictUnificator.get(OrePrefixes.circuit, Materials.IV, 8))
            .itemOutputs(controller)
            .fluidInputs(MaterialsAlloy.LAFIUM.getFluidStack(20 * INGOTS))
            .duration(8 * MINUTES)
            .eut(TierEU.RECIPE_LuV)
            .metadata(DisassemblerHelper.SKIP_DISASSEMBLY, true)
            .addTo(assemblerRecipes);
    }
}
