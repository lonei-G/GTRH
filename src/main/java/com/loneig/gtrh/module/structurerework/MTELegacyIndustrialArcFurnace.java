package com.loneig.gtrh.module.structurerework;

import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.tooltip.TooltipHelper;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.processing.MTEIndustrialArcFurnaceLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyIndustrialArcFurnace extends MTEIndustrialArcFurnaceLegacy {

    public MTELegacyIndustrialArcFurnace(int id) {
        super(id, "gtrh.structurerework.arc", "Industrial Arc Furnace");
    }

    private MTELegacyIndustrialArcFurnace(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyIndustrialArcFurnace(mName);
    }

    @Override
    public String getMachineType() {
        return "Arc Furnace, IAF";
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.arc");
        tt.addMachineType(getMachineType())
            .addInfo(TooltipHelper.parallelText("Width * Voltage Tier") + " Parallels")
            .addStaticSpeedInfo(3.5f)
            .addStaticEuEffInfo(1f)
            .addPollutionAmount(getPollutionPerSecond(null))
            .addController("Front center")
            .addStructureInfo("Size: nxnx3 [WxHxL] (Hollow)")
            .addStructureInfo("n can be 3, 5 or 7")
            .addCasingInfoMin(mCasingName, 10, false)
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
