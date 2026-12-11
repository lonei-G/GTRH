package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialCuttingMachineLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialCuttingMachine extends MTEIndustrialCuttingMachineLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialCuttingMachineLegacy>> STRUCTURE = LegacyStructure
        .of(
            MetaTileEntityIDs.Industrial_CuttingFactoryController,
            MTEIndustrialCuttingMachineLegacy.class,
            MTEIndustrialCuttingMachineLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialCuttingMachineLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialCuttingMachine(int id) {
        super(id, "gtrh.structurerework.cutter", "Industrial Cutting Machine");
    }

    private MTELegacyIndustrialCuttingMachine(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialCuttingMachine(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.cutter");
        tt.addMachineType(getMachineType())
            .addBulkMachineInfo(4, 3f, 0.75f)
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(3, 3, 5, true)
            .addController("Front center")
            .addCasingInfoMin("Cutting Factory Frames", 14, false)
            .addInputBus("Any Casing", 1)
            .addOutputBus("Any Casing", 1)
            .addInputHatch("Any Casing", 1)
            .addEnergyHatch("Any Casing", 1)
            .addMaintenanceHatch("Any Casing", 1)
            .addMufflerHatch("Any Casing", 1)
            .toolTipFinisher();
        return tt;
    }
}
