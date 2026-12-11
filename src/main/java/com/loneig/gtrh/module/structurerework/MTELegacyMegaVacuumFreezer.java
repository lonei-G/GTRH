package com.loneig.gtrh.module.structurerework;

import net.minecraft.util.EnumChatFormatting;

import bartworks.common.configs.Configuration;
import bartworks.common.tileentities.multis.mega.MTEMegaVacuumFreezerLegacy;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.tooltip.TooltipHelper;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyMegaVacuumFreezer extends MTEMegaVacuumFreezerLegacy {

    public MTELegacyMegaVacuumFreezer(int id) {
        super(id, "gtrh.structurerework.freezer", "Mega Vacuum Freezer");
    }

    private MTELegacyMegaVacuumFreezer(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyMegaVacuumFreezer(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.freezer");
        tt.addMachineType("Vacuum Freezer, MVF")
            .addInfo(
                TooltipHelper.coloredText(
                    TooltipHelper.italicText("\"Handles all things cooling!\""),
                    EnumChatFormatting.DARK_GRAY))
            .addStaticParallelInfo(Configuration.Multiblocks.megaMachinesMax)
            .addSeparator()
            .addTecTechHatchInfo()
            .addUnlimitedTierSkips()
            .addSeparator()
            .addInfo("Upgrade to Tier 2 to unlock " + EnumChatFormatting.DARK_AQUA + "Subspace Cooling.")
            .addInfo(
                "Will gain " + EnumChatFormatting.GOLD
                    + "perfect overclocks "
                    + EnumChatFormatting.GRAY
                    + "by "
                    + EnumChatFormatting.GREEN
                    + "consuming "
                    + EnumChatFormatting.LIGHT_PURPLE
                    + "coolants:")
            .addInfo(getCoolantTextFormatted("Molten Spacetime", "75", 1))
            .addInfo(getCoolantTextFormatted("Spatially Enlarged Fluid", "50", 2))
            .addInfo(getCoolantTextFormatted("Molten Eternity", "25", 3))
            .addSeparator()
            .addInfo(
                EnumChatFormatting.DARK_AQUA + "Reinforcing the structure allows the injection of exotic coolants,")
            .addInfo(
                EnumChatFormatting.DARK_AQUA + "enabling the capture of heat energy from miniature tears in spacetime,")
            .addInfo(EnumChatFormatting.DARK_AQUA + "massively increasing the efficiency of the cooling process.")
            .beginStructureBlock(15, 15, 15, true)
            .addController("Front center")
            .addEnergyHatch("Any Frost Proof Machine Casing", 1)
            .addMaintenanceHatch("Any Frost Proof Machine Casing", 1)
            .addInputHatch("Any Frost Proof Machine Casing", 1)
            .addOutputHatch("Any Frost Proof Machine Casing", 1)
            .addInputBus("Any Frost Proof Machine Casing", 1)
            .addOutputBus("Any Frost Proof Machine Casing", 1)
            .addStructureInfo(
                EnumChatFormatting.BLUE + "Base Multi (Tier "
                    + EnumChatFormatting.DARK_PURPLE
                    + 1
                    + EnumChatFormatting.BLUE
                    + "):")
            .addCasingInfoMinColored(
                "Frost Proof Machine Casing",
                EnumChatFormatting.GRAY,
                800,
                EnumChatFormatting.GOLD,
                false)
            .addStructureInfo(
                EnumChatFormatting.BLUE + "Tier "
                    + EnumChatFormatting.DARK_PURPLE
                    + 2
                    + EnumChatFormatting.BLUE
                    + " (Upgrades from Tier "
                    + EnumChatFormatting.DARK_PURPLE
                    + 1
                    + EnumChatFormatting.BLUE
                    + "):")
            .addCasingInfoMinColored(
                "Frost Proof Machine Casing",
                EnumChatFormatting.GRAY,
                700,
                EnumChatFormatting.GOLD,
                false)
            .addCasingInfoExactlyColored(
                "Infinity Cooled Casing",
                EnumChatFormatting.GRAY,
                384,
                EnumChatFormatting.GOLD,
                false)
            .toolTipFinisher();
        return tt;
    }

    private String getCoolantTextFormatted(String fluidType, String litersConsumed, int ocboost) {
        return String.format(
            "%s%s L/s%s : %s%d %s: %s%s",
            EnumChatFormatting.GREEN,
            litersConsumed,
            EnumChatFormatting.GRAY,
            EnumChatFormatting.GOLD,
            ocboost,
            EnumChatFormatting.GRAY,
            EnumChatFormatting.LIGHT_PURPLE,
            fluidType);
    }
}
