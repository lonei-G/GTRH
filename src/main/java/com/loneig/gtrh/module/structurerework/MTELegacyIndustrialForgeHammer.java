package com.loneig.gtrh.module.structurerework;

import static gregtech.api.enums.Mods.EnderIO;
import static gregtech.api.enums.Mods.Railcraft;
import static gregtech.api.enums.Mods.ThaumicBases;

import java.util.function.Supplier;

import net.minecraft.util.StatCollector;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.tooltip.TooltipHelper;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialForgeHammerLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialForgeHammer extends MTEIndustrialForgeHammerLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialForgeHammerLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Controller_IndustrialForgeHammer,
        MTEIndustrialForgeHammerLegacy.class,
        MTEIndustrialForgeHammerLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialForgeHammerLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialForgeHammer(int id) {
        super(id, "gtrh.structurerework.hammer", "Industrial Forge Hammer");
    }

    private MTELegacyIndustrialForgeHammer(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialForgeHammer(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.hammer");
        tt.addMachineType(getMachineType())
            .addInfo(TooltipHelper.parallelText("Voltage Tier * Anvil Tier * 8") + " Parallels")
            .addStaticSpeedInfo(2f)
            .addStaticEuEffInfo(1f)
            .addInfo("T1 - Vanilla Anvil");
        if (Railcraft.isModLoaded()) {
            tt.addInfo("T2 - Steel Anvil");
        }
        if (EnderIO.isModLoaded()) {
            tt.addInfo("T3 - Dark Steel Anvil");
        }
        if (ThaumicBases.isModLoaded()) {
            tt.addInfo("T3 - Thaumium Anvil");
            tt.addInfo("T4 - Void Metal Anvil");
        }

        tt.addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(3, 3, 3, true)
            .addController("Front center")
            .addCasingInfoMin("Forge Casing", 6, false)
            .addInputBus("Any Casing", 1)
            .addOutputBus("Any Casing", 1)
            .addInputHatch("Any Casing", 1)
            .addOutputHatch("Any Casing", 1)
            .addEnergyHatch("Any Casing", 1)
            .addMaintenanceHatch("Any Casing", 1)
            .addMufflerHatch("Any Casing", 1)
            .addOtherStructurePart(
                StatCollector.translateToLocal("GTPP.tooltip.structure.anvil"),
                "In the center of 3x3x3 structure",
                2)
            .toolTipFinisher();
        return tt;
    }
}
