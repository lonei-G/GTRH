package com.loneig.gtrh.module.structurerework;

import java.util.function.Supplier;

import com.gtnewhorizon.structurelib.structure.IStructureDefinition;

import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.util.MultiblockTooltipBuilder;
import gtPlusPlus.xmod.gregtech.common.tileentities.machines.multi.production.MTEFrothFlotationCellLegacy;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyFlotationCell extends MTEFrothFlotationCellLegacy {

    private static final Supplier<IStructureDefinition<MTEFrothFlotationCellLegacy>> STRUCTURE = LegacyStructure.of(
        MetaTileEntityIDs.Controller_Flotation_Cell,
        MTEFrothFlotationCellLegacy.class,
        MTEFrothFlotationCellLegacy::getStructureDefinition);

    @Override
    public IStructureDefinition<MTEFrothFlotationCellLegacy> getStructureDefinition() {
        return STRUCTURE.get();
    }

    public MTELegacyFlotationCell(int id) {
        super(id, "gtrh.structurerework.flotation", "Flotation Cell");
    }

    private MTELegacyFlotationCell(String name) {
        super(name);
    }

    @Override
    public IMetaTileEntity newMetaEntity(IGregTechTileEntity tile) {
        return new MTELegacyFlotationCell(mName);
    }

    @Override
    protected MultiblockTooltipBuilder createTooltip() {
        MultiblockTooltipBuilder tt = new LegacyMachineTooltip("gtrh.structurerework.flotation");
        tt.addMachineType(getMachineType())
            .addInfo("Process that milled ore!")
            .addInfo("You can only ever process one type of material per controller")
            .addPerfectOCInfo()
            .addPollutionAmount(getPollutionPerSecond(null))
            .beginStructureBlock(7, 9, 7, true)
            .addController("Front Center")
            .addCasingInfoMin("Inconel Reinforced Casing", 68, false)
            .addCasingInfoMin("Flotation Casing", 52, false)
            .addInputBus("Bottom Casing", 1)
            .addInputHatch("Bottom Casing", 1)
            .addOutputHatch("Bottom Casing", 1)
            .addEnergyHatch("Bottom Casing", 1)
            .addMaintenanceHatch("Bottom Casing", 1)
            .toolTipFinisher();
        return tt;
    }
}
