package com.shear.slicer3;

import soot.Unit;
import soot.SootMethod;

import java.util.LinkedHashSet;
import java.util.Set;

public class SliceResult {

    private final SootMethod method;
    private final Set<Unit> slicedUnits = new LinkedHashSet<>();

    public SliceResult(SootMethod method) {
        this.method = method;
    }

    public void addUnit(Unit unit) {
        slicedUnits.add(unit);
    }

    public SootMethod getMethod() {
        return method;
    }

    public Set<Unit> getSlicedUnits() {
        return slicedUnits;
    }
}