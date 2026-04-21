// package com.shear.slicer3;

// import soot.Unit;

// public class SlicePrinter {

//     public static void printSlice(SliceResult result) {

//         System.out.println("\n======== SLICE FOR METHOD ========");
//         System.out.println(result.getMethod().getSignature());

//         for (Unit unit : result.getSlicedUnits()) {
//             System.out.println(unit);
//         }

//         System.out.println("===================================\n");
//     }
// }

package com.shear.slicer3;

import soot.Unit;

public class SlicePrinter {

    // ============================
    // Existing Print Method (unchanged)
    // ============================
    public static void printSlice(SliceResult result) {

        System.out.println("\n======== SLICE FOR METHOD ========");
        System.out.println(result.getMethod().getSignature());

        for (Unit unit : result.getSlicedUnits()) {
            System.out.println(unit);
        }

        System.out.println("===================================\n");
    }

    // ============================
    // NEW METHOD for Module 4 (ML)
    // ============================
    public static String sliceToString(SliceResult result) {

        StringBuilder builder = new StringBuilder();

        builder.append("METHOD: ")
               .append(result.getMethod().getSignature())
               .append("\n");

        for (Unit unit : result.getSlicedUnits()) {
            builder.append(unit.toString())
                   .append("\n");
        }

        return builder.toString();
    }
}