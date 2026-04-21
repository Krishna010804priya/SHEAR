// package com.shear.scanner;

// import com.shear.classifier.*;
// import soot.*;

// public class EntryPointScanner {

//     public static void scan() {

//         System.out.println("Scanning Entry Points...");

//         for (SootClass sc : Scene.v().getApplicationClasses()) {

//             for (SootMethod method : sc.getMethods()) {

//                 if (!method.isConcrete())
//                     continue;

//                 MethodSummary summary =
//                         MethodClassifier.classify(method);

//                 System.out.println(method.getSignature()
//                         + " ==> "
//                         + summary.getType());
//                 System.out.println("-------------------------------------------------------------------");
//             }
//         }

//         System.out.println("Module 1 Completed.");
//     }
// }

package com.shear.scanner;

import com.shear.classifier.*;
import soot.*;

import java.util.HashMap;
import java.util.Map;

public class EntryPointScanner {

    public static Map<SootMethod, MethodSummary> scan() {

        System.out.println("Scanning Entry Points...");

        Map<SootMethod, MethodSummary> summaries = new HashMap<>();

        for (SootClass sc : Scene.v().getApplicationClasses()) {

            for (SootMethod method : sc.getMethods()) {

                if (!method.isConcrete())
                    continue;

                MethodSummary summary =
                        MethodClassifier.classify(method);

                // Store result for Module 2
                summaries.put(method, summary);

                System.out.println(method.getSignature()
                        + " ==> "
                        + summary.getType());
                System.out.println("----------------------------------------------------------------------------------");
            }
        }

        System.out.println("Module 1 Completed.");

        return summaries;
    }
}