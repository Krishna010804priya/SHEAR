package com.shear.callgraph;

// import soot.*;
import soot.Scene;
import soot.PackManager;

public class CallGraphBuilder {

    public static void build() {

        PackManager.v().runPacks();

        System.out.println("Call Graph Constructed Successfully.");
        System.out.println("Total Classes: " + Scene.v().getApplicationClasses().size());
        System.out.println("Total Methods: " +
        Scene.v().getApplicationClasses()
                .stream()
                .mapToInt(sc -> sc.getMethods().size())
                .sum());
    }
}

