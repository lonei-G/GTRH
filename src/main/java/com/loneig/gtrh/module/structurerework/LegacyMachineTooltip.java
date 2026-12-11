package com.loneig.gtrh.module.structurerework;

import net.minecraft.util.StatCollector;

import gregtech.api.util.GTSplit;
import gregtech.api.util.MultiblockTooltipBuilder;

/** Use the translated legacy description when present, otherwise render the original builder. */
final class LegacyMachineTooltip extends MultiblockTooltipBuilder {

    private final String primary;
    private final String secondary;

    LegacyMachineTooltip(String key) {
        primary = key + ".tooltip";
        secondary = primary + "_secondary";
    }

    @Override
    public String[] getInformation() {
        return StatCollector.canTranslate(primary) ? GTSplit.splitLocalized(primary) : super.getInformation();
    }

    @Override
    public String[] getStructureInformation() {
        return StatCollector.canTranslate(secondary) ? GTSplit.splitLocalized(secondary)
            : super.getStructureInformation();
    }
}
