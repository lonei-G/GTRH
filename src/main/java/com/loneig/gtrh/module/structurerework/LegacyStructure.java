package com.loneig.gtrh.module.structurerework;

import java.util.function.Function;
import java.util.function.Supplier;

import com.google.common.base.Suppliers;
import com.gtnewhorizon.structurelib.structure.IStructureDefinition;
import com.gtnewhorizon.structurelib.structure.IStructureElement;

import gregtech.api.GregTechAPI;
import gregtech.api.enums.MetaTileEntityIDs;
import gregtech.api.interfaces.metatileentity.IMetaTileEntity;

final class LegacyStructure<T> implements IStructureDefinition<T> {

    private final String piece;
    private final IStructureDefinition<T> original;

    private LegacyStructure(String piece, IStructureDefinition<T> original) {
        this.piece = piece;
        this.original = original;
    }

    static <T extends IMetaTileEntity> Supplier<IStructureDefinition<T>> of(MetaTileEntityIDs id, Class<T> type,
        Function<T, IStructureDefinition<T>> structure) {
        return Suppliers.memoize(() -> {
            T controller = type.cast(GregTechAPI.METATILEENTITIES[id.ID]);
            return new LegacyStructure<>(controller.getMetaName(), structure.apply(controller));
        })::get;
    }

    @Override
    public IStructureElement<T>[] getStructureFor(String name) {
        return original.getStructureFor(piece);
    }

    @Override
    public boolean isContainedInStructure(String name, int a, int b, int c) {
        return original.isContainedInStructure(piece, a, b, c);
    }
}
