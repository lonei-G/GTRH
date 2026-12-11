package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialCentrifugeLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialCentrifuge extends MTEIndustrialCentrifugeLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialCentrifugeLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Industrial_Centrifuge,
        MTEIndustrialCentrifugeLegacy.class,
        MTEIndustrialCentrifugeLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialCentrifugeLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialCentrifuge(int id) {
        super(id, "gtrh.structurerework.centrifuge", "Industrial Centrifuge");
    }

    private MTELegacyIndustrialCentrifuge(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialCentrifuge(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.centrifuge");
        tt.addMachineType(getMachineType())
            .addBulkMachineInfo(6, 2.25F, 0.9F)
            .addInfo("Disable animations with a screwdriver")
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(3, 3, 3, true)
            .addController("Front Center")
            .addCasingInfoMin("Centrifuge Casings", 6, false)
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
