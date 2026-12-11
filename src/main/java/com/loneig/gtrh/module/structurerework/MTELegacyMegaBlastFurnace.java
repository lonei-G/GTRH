package com.loneig.gtrh.module.structurerework;

import net.minecraft.util.EnumChatFormatting;

import bartworks.common.configs.Configuration;
import bartworks.common.tileentities.multis.mega.MTEMegaBlastFurnaceLegacy;
import gregtech.api.enums.VoltageIndex;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.tooltip.TooltipHelper;
import gregtech.common.misc.GTStructureChannels;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyMegaBlastFurnace extends MTEMegaBlastFurnaceLegacy {

    public MTELegacyMegaBlastFurnace(int id) {
        super(id, "gtrh.structurerework.blast", "Mega Blast Furnace");
    }

    private MTELegacyMegaBlastFurnace(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyMegaBlastFurnace(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.blast");
        tt.addMachineType("Blast Furnace, MEBF, MBF")
            .addStaticParallelInfo(Configuration.Multiblocks.megaMachinesMax)
            .addInfo(
                TooltipHelper.effText("-5%") + " EU Usage per "
                    + TooltipHelper.coloredText("900K", EnumChatFormatting.RED)
                    + " above the recipe requirement")
            .addSeparator()
            .addInfo(
                "Increases Heat by " + EnumChatFormatting.RED
                    + "100K"
                    + EnumChatFormatting.GRAY
                    + " for every "
                    + TooltipHelper.tierText("Voltage")
                    + " tier past "
                    + EnumChatFormatting.AQUA
                    + "MV")
            .addInfo(
                "Every " + EnumChatFormatting.RED
                    + "1800K"
                    + EnumChatFormatting.GRAY
                    + " over the recipe requirement grants 1 "
                    + EnumChatFormatting.LIGHT_PURPLE
                    + "Perfect Overclock")
            .addSeparator()
            .addTecTechHatchInfo()
            .addUnlimitedTierSkips()
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(15, 20, 15, true)
            .addEnergyHatchGlassTier()
            .addMinGlassForLaser(VoltageIndex.UV)
            .addController("Front center, 3rd layer")
            .addCasingInfoRange("Heat Proof Machine Casing", 0, 447, false)
            .addCasingInfoExactly("Heating Coils", 864, true)
            .addCasingInfoExactly("Any Tiered Glass", 1007, true)
            .addEnergyHatch("Any bottom layer casing")
            .addMaintenanceHatch("Any bottom layer casing")
            .addMufflerHatch("Top middle")
            .addInputBus("Any bottom layer casing")
            .addInputHatch("Any bottom layer casing")
            .addOutputBus("Any bottom layer casing")
            .addOutputHatch("Any Heat Proof Machine Casing")
            .addStructureHint("This Mega Multiblock is too big to have its structure hologram displayed fully.")
            .addSubChannelUsage(GTStructureChannels.BOROGLASS)
            .addSubChannelUsage(GTStructureChannels.HEATING_COIL)
            .toolTipFinisher();
        return tt;
    }
}
