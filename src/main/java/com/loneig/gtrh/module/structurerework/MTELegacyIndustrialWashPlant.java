package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialWashPlantLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialWashPlant extends MTEIndustrialWashPlantLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialWashPlantLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Industrial_WashPlant,
        MTEIndustrialWashPlantLegacy.class,
        MTEIndustrialWashPlantLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialWashPlantLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialWashPlant(int id) {
        super(id, "gtrh.structurerework.washer", "Industrial Wash Plant");
    }

    private MTELegacyIndustrialWashPlant(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialWashPlant(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.washer");
        tt.addMachineType(getMachineType())
            .addBulkMachineInfo(4, 5f, 1f)
            .addInfo("Can be configured with a screwdriver to also do Simple Washer and process Chemical Bathing")
            .addInfo("Always requires an Input Hatch full of water to refill structure")
            .addInfo("Need to be filled with water")
            .addInfo("Will automatically fill water from input hatch")
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(5, 3, 7, true)
            .addController("Front center")
            .addCasingInfoMin("Wash Plant Casings", 40, false)
            .addInputBus("Any Casing", 1)
            .addOutputBus("Any Casing", 1)
            .addInputHatch("Any Casing", 1)
            .addOutputHatch("Any Casing", 1)
            .addEnergyHatch("Any Casing", 1)
            .addMaintenanceHatch("Any Casing", 1)
            .addMufflerHatch("Any Casing", 1)
            .toolTipFinisher();
        return tt;
    }
}
