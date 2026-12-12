/*
 * Copyright (c) 2018-2020 bartimaeusnek Permission is hereby granted, free of charge, to any person obtaining a copy of
 * this software and associated documentation files (the "Software"), to deal in the Software without restriction,
 * including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following
 * conditions: The above copyright notice and this permission notice shall be included in all copies or substantial
 * portions of the Software. THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED,
 * INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
 * IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN
 * ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER
 * DEALINGS IN THE SOFTWARE.
 */

// Adapted for GTRH from GTNewHorizons/GT5-Unofficial 5.09.54.277 (2026-12-12).
package com.loneig.gtrh.module.structurerework;

import static com.gtnewhorizon.structurelib.structure.StructureUtility.ofBlock;
import static com.gtnewhorizon.structurelib.structure.StructureUtility.onElementPass;
import static gregtech.api.enums.HatchElement.Energy;
import static gregtech.api.enums.HatchElement.ExoticEnergy;
import static gregtech.api.enums.HatchElement.InputBus;
import static gregtech.api.enums.HatchElement.InputHatch;
import static gregtech.api.enums.HatchElement.Maintenance;
import static gregtech.api.enums.HatchElement.OutputBus;
import static gregtech.api.enums.HatchElement.OutputHatch;
import static gregtech.api.enums.Textures.BlockIcons.OVERLAY_FRONT_VACUUM_FREEZER;
import static gregtech.api.enums.Textures.BlockIcons.OVERLAY_FRONT_VACUUM_FREEZER_ACTIVE;
import static gregtech.api.enums.Textures.BlockIcons.OVERLAY_FRONT_VACUUM_FREEZER_ACTIVE_GLOW;
import static gregtech.api.enums.Textures.BlockIcons.OVERLAY_FRONT_VACUUM_FREEZER_GLOW;
import static gregtech.api.enums.Textures.BlockIcons.casingTexturePages;
import static gregtech.api.util.GTStructureUtility.buildHatchAdder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import javax.annotation.Nonnull;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraftforge.fluids.FluidStack;

import com.gtnewhorizon.structurelib.alignment.constructable.ISurvivalConstructable;
import com.gtnewhorizon.structurelib.structure.IItemSource;
import com.gtnewhorizon.structurelib.structure.IStructureDefinition;
import com.gtnewhorizon.structurelib.structure.StructureDefinition;

import bartworks.common.configs.Configuration;
import bartworks.common.tileentities.multis.mega.MegaMultiBlockBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.GregTechAPI;
import gregtech.api.enums.Materials;
import gregtech.api.enums.SoundResource;
import gregtech.api.enums.Textures;
import gregtech.api.interfaces.ITexture;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;
import gregtech.api.interfaces.tileentity.ICasingTextureProvider;
import gregtech.api.interfaces.tileentity.IGregTechDeviceInformation;
import gregtech.api.interfaces.tileentity.IGregTechTileEntity;
import gregtech.api.logic.ProcessingLogic;
import gregtech.api.metatileentity.implementations.MTEHatchInput;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMaps;
import gregtech.api.structure.error.StructureError;
import gregtech.api.structure.error.StructureErrorRegistry;
import gregtech.api.util.GTRecipe;
import gregtech.api.util.MultiblockTooltipBuilder;
import gregtech.api.util.OverclockCalculator;
import gregtech.api.util.shutdown.ShutDownReasonRegistry;
import gregtech.api.util.tooltip.TooltipHelper;
import gregtech.common.blocks.BlockCasingsAbstract;

@IMetaTileEntity.SkipGenerateDescription
@IMetaTileEntity.SkipGenerateName
public final class MTELegacyMegaVacuumFreezer extends MegaMultiBlockBase<MTELegacyMegaVacuumFreezer>
    implements ISurvivalConstructable, ICasingTextureProvider {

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

    private int mCasingFrostProof = 0;
    private int mTier = 1;

    private static class SubspaceCoolingFluid {

        public Materials material;
        public int perfectOverclocks;
        // Consumption per second of runtime
        public long amount;

        public SubspaceCoolingFluid(Materials material, int perfectOverclocks, long amount) {
            this.material = material;
            this.perfectOverclocks = perfectOverclocks;
            this.amount = amount;
        }

        public FluidStack getStack() {
            FluidStack stack = material.getFluid(amount);
            if (stack == null) {
                return material.getMolten(amount);
            }
            return stack;
        }
    }

    private static final ArrayList<SubspaceCoolingFluid> SUBSPACE_COOLING_FLUIDS = new ArrayList<>(
        Arrays.asList(
            new SubspaceCoolingFluid(Materials.SpaceTime, 1, 75),
            new SubspaceCoolingFluid(Materials.Space, 2, 50),
            new SubspaceCoolingFluid(Materials.Eternity, 3, 25)));

    private SubspaceCoolingFluid currentCoolingFluid = null;

    private static final int CASING_INDEX = 17;
    private static final int CASING_INDEX_T2 = ((BlockCasingsAbstract) GregTechAPI.sBlockCasings8).getTextureIndex(14);
    private static final String STRUCTURE_PIECE_MAIN = "main";
    private static final String STRUCTURE_PIECE_MAIN_T2 = "main_t2";

    private static String[][] createShape(boolean upgraded) {
        String[][] shape = new String[15][15];
        for (int z = 0; z < 15; z++) {
            for (int y = 0; y < 15; y++) {
                char[] row = new char[15];
                for (int x = 0; x < 15; x++) {
                    row[x] = casingAt(x, y, z, upgraded);
                }
                shape[z][y] = new String(row);
            }
        }
        return shape;
    }

    private static char casingAt(int x, int y, int z, boolean upgraded) {
        if (z == 0 && y == 7 && x == 7) return '~';
        int dx = Math.min(x, 14 - x);
        int dy = Math.min(y, 14 - y);
        int dz = Math.min(z, 14 - z);
        if (dy == 0) return 'A';
        if (dx != 0 && dz != 0) return ' ';

        // Tier 2 has three concentric rings on each of the four vertical faces.
        int ring = Math.min(dy, Math.max(dx, dz));
        return upgraded && (ring == 1 || ring == 3 || ring == 5) ? 'B' : 'A';
    }

    private static final IStructureDefinition<MTELegacyMegaVacuumFreezer> STRUCTURE_DEFINITION = StructureDefinition
        .<MTELegacyMegaVacuumFreezer>builder()
        .addShape(STRUCTURE_PIECE_MAIN, createShape(false))
        .addShape(STRUCTURE_PIECE_MAIN_T2, createShape(true))
        .addElement(
            'A',
            buildHatchAdder(MTELegacyMegaVacuumFreezer.class)
                .atLeast(Energy.or(ExoticEnergy), InputHatch, InputBus, OutputHatch, OutputBus, Maintenance)
                .casingIndex(CASING_INDEX)
                .hint(1)
                .buildAndChain(onElementPass(x -> x.mCasingFrostProof++, ofBlock(GregTechAPI.sBlockCasings2, 1))))
        // Infinity Cooled Casing
        .addElement('B', ofBlock(GregTechAPI.sBlockCasings8, 14))
        .build();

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

    @Override
    public IStructureDefinition<MTELegacyMegaVacuumFreezer> getStructureDefinition() {
        return STRUCTURE_DEFINITION;
    }

    @Override
    public void construct(ItemStack aStack, boolean aHintsOnly) {
        if (aStack.stackSize == 1) {
            this.buildPiece(STRUCTURE_PIECE_MAIN, aStack, aHintsOnly, 7, 7, 0);
        } else {
            this.buildPiece(STRUCTURE_PIECE_MAIN_T2, aStack, aHintsOnly, 7, 7, 0);
        }
    }

    @Override
    public int survivalConstruct(ItemStack stackSize, int elementBudget, IItemSource source, EntityPlayerMP actor) {
        if (this.mMachine) return -1;
        int realBudget = elementBudget >= 200 ? elementBudget : Math.min(200, elementBudget * 5);
        if (stackSize.stackSize == 1) {
            return this
                .survivalBuildPiece(STRUCTURE_PIECE_MAIN, stackSize, 7, 7, 0, realBudget, source, actor, false, true);
        } else {
            return this.survivalBuildPiece(
                STRUCTURE_PIECE_MAIN_T2,
                stackSize,
                7,
                7,
                0,
                realBudget,
                source,
                actor,
                false,
                true);
        }
    }

    @Override
    public RecipeMap<?> getRecipeMap() {
        return RecipeMaps.vacuumFreezerRecipes;
    }

    @Override
    public void loadNBTData(NBTTagCompound aNBT) {
        super.loadNBTData(aNBT);
        if (!aNBT.hasKey(BATCH_MODE_NBT_KEY)) {
            this.batchMode = aNBT.getBoolean("mUseMultiparallelMode");
        }
    }

    private SubspaceCoolingFluid findSubspaceCoolingFluid() {
        // Loop over all hatches and find the first match with a valid fluid
        for (MTEHatchInput hatch : mInputHatches) {
            Optional<SubspaceCoolingFluid> fluid = SUBSPACE_COOLING_FLUIDS.stream()
                .filter(candidate -> drain(hatch, candidate.getStack(), false))
                .findFirst();
            if (fluid.isPresent()) return fluid.get();
        }
        return null;
    }

    @Override
    protected ProcessingLogic createProcessingLogic() {
        return new ProcessingLogic() {

            @Nonnull
            @Override
            protected OverclockCalculator createOverclockCalculator(@Nonnull GTRecipe recipe) {
                // Check if the freezer is T2
                if (mTier == 1) return super.createOverclockCalculator(recipe);

                // First try to detect the current fluid used for subspace cooling.
                currentCoolingFluid = findSubspaceCoolingFluid();

                return super.createOverclockCalculator(recipe)
                    .setMachineHeat(
                        currentCoolingFluid == null ? 0
                            : currentCoolingFluid.perfectOverclocks * OverclockCalculator.HEAT_OVERCLOCK_THRESHOLD)
                    .setRecipeHeat(0)
                    .setHeatOC(true)
                    .setHeatDiscount(false);
            }
        }.noRecipeCaching()
            .setMaxParallelSupplier(this::getTrueParallel);
    }

    @Override
    public int getMaxParallelRecipes() {
        return Configuration.Multiblocks.megaMachinesMax;
    }

    @Override
    protected void runMachine(IGregTechTileEntity aBaseMetaTileEntity, long aTick) {
        super.runMachine(aBaseMetaTileEntity, aTick);
        // Every second while running, consume subspace coolant fluid
        if (mMaxProgresstime > 0 && aTick % 20 == 0) {
            // Subspace cooling only allowed for T2 freezer
            if (mTier == 2) {
                // Try to drain the coolant fluid if it exists. If failed, stop the machine with an error
                if (this.currentCoolingFluid != null) {
                    FluidStack fluid = this.currentCoolingFluid.getStack();
                    for (MTEHatchInput hatch : mInputHatches) {
                        if (drain(hatch, fluid, false)) {
                            drain(hatch, fluid, true);
                            return;
                        }
                    }
                    // If we exited this loop without returning from the function, no matching fluid was found, so
                    // stop the machine - we ran out of coolant
                    stopMachine(ShutDownReasonRegistry.outOfFluid(fluid));
                }
            }
        }
    }

    // -------------- TEC TECH COMPAT ----------------

    @Override
    public void checkMachine(IGregTechTileEntity aBaseMetaTileEntity, ItemStack aStack, List<StructureError> errors) {
        mCasingFrostProof = 0;
        mTier = -1;
        if (checkPiece(STRUCTURE_PIECE_MAIN, 7, 7, 0, null)) {
            mTier = 1;
        } else {
            mCasingFrostProof = 0;
            clearHatches();
            if (checkPiece(STRUCTURE_PIECE_MAIN_T2, 7, 7, 0, null)) {
                mTier = 2;
            } else {
                // Cannot recognize structure, but emitting errors for either could be confusing
                errors.add(StructureErrorRegistry.UNKNOWN_TIER);
                return;
            }
        }
        checkCasingMin(errors, mCasingFrostProof, 700);
        checkHasMaintenanceHatch(errors);
        checkHasAnyEnergy(errors);
        checkHasAnyInput(errors);
        checkHasAnyOutput(errors);
    }

    @Override
    public ITexture[] getTexture(IGregTechTileEntity aBaseMetaTileEntity, ForgeDirection side, ForgeDirection aFacing,
        int colorIndex, boolean aActive, boolean redstoneLevel) {
        return Textures.BlockIcons.createTextureWithCasing(
            this,
            side,
            aFacing,
            aActive,
            OVERLAY_FRONT_VACUUM_FREEZER,
            OVERLAY_FRONT_VACUUM_FREEZER_GLOW,
            OVERLAY_FRONT_VACUUM_FREEZER_ACTIVE,
            OVERLAY_FRONT_VACUUM_FREEZER_ACTIVE_GLOW);
    }

    @Override
    public ITexture getCasingTexture() {
        return casingTexturePages[0][17];
    }

    @Override
    public String[] getInfoData() {
        ArrayList<String> info = new ArrayList<>(Arrays.asList(super.getInfoData()));
        info.add(IGregTechDeviceInformation.encode("BW.infoData.mega_vacuum_freezer.tier", mTier));
        if (mTier == 2) {
            if (currentCoolingFluid != null) {
                info.add(
                    IGregTechDeviceInformation.encode(
                        "BW.infoData.mega_vacuum_freezer.subspace_cooling.active",
                        currentCoolingFluid.getStack()
                            .getLocalizedName()));
            } else {
                info.add("BW.infoData.mega_vacuum_freezer.subspace_cooling.inactive");
            }
        }
        return info.toArray(new String[] {});
    }

    @Override
    public boolean supportsBatchMode() {
        return true;
    }

    @Override
    public boolean supportsVoidProtection() {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    protected SoundResource getActivitySoundLoop() {
        return SoundResource.GT_MACHINES_MULTI_MEGA_VACUUM_FREEZER_LOOP;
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
