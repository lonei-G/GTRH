package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialMixerLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialMixer extends MTEIndustrialMixerLegacy {

    private static final Supplier<IStructureDefinition<MTEIndustrialMixerLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Industrial_Mixer,
        MTEIndustrialMixerLegacy.class,
        MTEIndustrialMixerLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEIndustrialMixerLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyIndustrialMixer(int id) {
        super(id, "gtrh.structurerework.mixer", "Industrial Mixer");
    }

    private MTELegacyIndustrialMixer(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialMixer(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.mixer");
        tt.addMachineType(getMachineType())
            .addBulkMachineInfo(8, 3.5f, 1f)
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(3, 4, 3, false)
            .addController("Front center, 2nd layer")
            .addCasingInfoMin(mCasingName, 5, false)
            .addCasingInfoMin(mCasingName2, 2, false)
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
