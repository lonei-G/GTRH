package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialSifterLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialSifter extends MTEIndustrialSifterLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialSifterLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Industrial_Sifter,
        MTEIndustrialSifterLegacy.class,
        MTEIndustrialSifterLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialSifterLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialSifter(int id) {
        super(id, "gtrh.structurerework.sifter", "Industrial Sifter");
    }

    private MTELegacyIndustrialSifter(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialSifter(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.sifter");
        tt.addMachineType(getMachineType())
            .addBulkMachineInfo(4, 5f, 0.75f)
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(5, 3, 5, false)
            .addController("Front bottom center")
            .addCasingInfoMin("Sieve Grate", 18, false)
            .addCasingInfoMin("Sieve Casings", 35, false)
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
