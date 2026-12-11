package com.loneig.gtrh.module.structurerework;

import static goodgenerator.main.GGConfigLoader.CoolantEfficiency;
import static goodgenerator.main.GGConfigLoader.ExcitedLiquidCoe;
import static goodgenerator.main.GGConfigLoader.LiquidAirConsumptionPerSecond;

import net.minecraft.util.EnumChatFormatting;

import goodgenerator.blocks.tileEntity.MTEMultiNqGeneratorLegacy;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyLargeNaquadahReactor extends MTEMultiNqGeneratorLegacy {

    public MTELegacyLargeNaquadahReactor(int id) {
        super(id, "gtrh.structurerework.reactor", "Large Naquadah Reactor");
    }

    private MTELegacyLargeNaquadahReactor(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyLargeNaquadahReactor(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        final MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.reactor");
        tt.addMachineType("Naquadah Reactor, LNR")
            .addInfo("Environmentally Friendly!")
            .addInfo("Generate power from high-energy liquids")
            .addInfo(
                String.format(
                    "Consumes %s%d L/s Liquid Air%s to keep running, otherwise" + EnumChatFormatting.YELLOW
                        + " it will void your fuel"
                        + EnumChatFormatting.GRAY
                        + ".",
                    EnumChatFormatting.AQUA,
                    LiquidAirConsumptionPerSecond,
                    EnumChatFormatting.GRAY))
            .addInfo(
                "The reactor will explode when there is more than" + EnumChatFormatting.RED
                    + " ONE"
                    + EnumChatFormatting.GRAY
                    + " type of fuel in hatches!")
            .addInfo("Input liquid nuclear fuel or liquid naquadah fuel")
            .addSeparator()
            .addInfo(
                "Can increase " + EnumChatFormatting.LIGHT_PURPLE
                    + "efficiency "
                    + EnumChatFormatting.GRAY
                    + "by "
                    + EnumChatFormatting.WHITE
                    + "consuming "
                    + EnumChatFormatting.BLUE
                    + "coolants:")
            .addInfo(getCoolantTextFormatted("IC2 Coolant", "1000", CoolantEfficiency[3]))
            .addInfo(getCoolantTextFormatted("Super Coolant", "1000", CoolantEfficiency[2]))
            .addInfo(getCoolantTextFormatted("Cryotheum", "1000", CoolantEfficiency[1]))
            .addInfo(getCoolantTextFormatted("Tachyon Rich Temporal Fluid", "20", CoolantEfficiency[0]))
            .addSeparator()
            .addInfo(
                "Can increase " + EnumChatFormatting.LIGHT_PURPLE
                    + "output power and fuel usage "
                    + EnumChatFormatting.GRAY
                    + "by "
                    + EnumChatFormatting.WHITE
                    + "consuming "
                    + EnumChatFormatting.RED
                    + "excited liquid:")
            .addInfo(getExcitedTextFormatted("Molten Caesium", "180", ExcitedLiquidCoe[4]))
            .addInfo(getExcitedTextFormatted("Molten Uranium-235", "180", ExcitedLiquidCoe[3]))
            .addInfo(getExcitedTextFormatted("Molten Naquadah", "20", ExcitedLiquidCoe[2]))
            .addInfo(getExcitedTextFormatted("Molten Atomic Separation Catalyst", "20", ExcitedLiquidCoe[1]))
            .addInfo(getExcitedTextFormatted("Spatially Enlarged Fluid", "20", ExcitedLiquidCoe[0]))
            .addTecTechHatchInfo()
            .beginStructureBlock(7, 8, 7, true)
            .addController("Front bottom center")
            .addCasingInfoExactly("Field Restriction Casing", 48, false)
            .addCasingInfoExactly("Radiation Proof Steel Frame Box", 36, false)
            .addCasingInfoExactly("Tungstensteel Pipe Casing", 6, false)
            .addCasingInfoExactly("Radiation Proof Machine Casing", 121, false)
            .addDynamoHatch("Any bottom layer casing, only accept ONE!")
            .addInputHatch("Any bottom layer casing")
            .addOutputHatch("Any bottom layer casing")
            .addMaintenanceHatch("Any bottom layer casing")
            .toolTipFinisher();
        return tt;
    }
}
