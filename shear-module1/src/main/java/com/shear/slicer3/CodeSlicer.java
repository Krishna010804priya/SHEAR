// package com.shear.slicer3;

// import com.shear.util.SensitiveAPIs;
// import soot.*;
// import soot.jimple.*;
// import soot.toolkits.graph.ExceptionalUnitGraph;
// import soot.toolkits.scalar.SimpleLocalDefs;

// import java.util.*;

// public class CodeSlicer {

//     public List<SliceResult> sliceMethod(SootMethod method) {

//         List<SliceResult> results = new ArrayList<>();

//         if (!method.hasActiveBody())
//             return results;

//         Body body = method.getActiveBody();
//         ExceptionalUnitGraph graph = new ExceptionalUnitGraph(body);
//         SimpleLocalDefs localDefs = new SimpleLocalDefs(graph);

//         for (Unit unit : body.getUnits()) {

//             if (!(unit instanceof Stmt))
//                 continue;

//             Stmt stmt = (Stmt) unit;

//             if (stmt.containsInvokeExpr()) {

//                 InvokeExpr invokeExpr = stmt.getInvokeExpr();
//                 String signature = invokeExpr.getMethod().getSignature();

//                 if (SensitiveAPIs.isSensitive(signature)) {

//                     System.out.println("🔥 Sensitive Call Found: " + signature);

//                     SliceResult result = new SliceResult(method);

//                     // Add sensitive statement
//                     result.addUnit(unit);

//                     // Perform backward tracing
//                     traceDependencies(stmt, localDefs, result, new HashSet<>());

//                     results.add(result);
//                 }
//             }
//         }

//         return results;
//     }

//     private void traceDependencies(
//             Stmt stmt,
//             SimpleLocalDefs localDefs,
//             SliceResult result,
//             Set<Value> visitedValues) {

//         for (ValueBox box : stmt.getUseBoxes()) {

//             Value value = box.getValue();

//             if (!(value instanceof Local))
//                 continue;

//             if (visitedValues.contains(value))
//                 continue;

//             visitedValues.add(value);

//             List<Unit> defs = localDefs.getDefsOfAt((Local) value, stmt);

//             for (Unit defUnit : defs) {

//                 result.addUnit(defUnit);

//                 if (defUnit instanceof Stmt) {
//                     traceDependencies(
//                             (Stmt) defUnit,
//                             localDefs,
//                             result,
//                             visitedValues);
//                 }
//             }
//         }
//     }
// }

package com.shear.slicer3;

import com.shear.util.SensitiveAPIs;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.scalar.SimpleLocalDefs;

import java.util.*;

public class CodeSlicer {

    public List<SliceResult> sliceMethod(SootMethod method) {

        List<SliceResult> results = new ArrayList<>();

        if (!method.hasActiveBody())
            return results;

        Body body = method.getActiveBody();
        ExceptionalUnitGraph graph = new ExceptionalUnitGraph(body);
        SimpleLocalDefs localDefs = new SimpleLocalDefs(graph);

        // 🔵 Create ONE merged slice per method
        SliceResult mergedSlice = new SliceResult(method);

        boolean foundSensitive = false;

        for (Unit unit : body.getUnits()) {

            if (!(unit instanceof Stmt))
                continue;

            Stmt stmt = (Stmt) unit;

            if (stmt.containsInvokeExpr()) {

                InvokeExpr invokeExpr = stmt.getInvokeExpr();
                String signature = invokeExpr.getMethod().getSignature();

                if (SensitiveAPIs.isSensitive(signature)) {

                    System.out.println("🔥 Sensitive Call Found: " + signature);

                    foundSensitive = true;

                    // Add sensitive statement
                    mergedSlice.addUnit(unit);

                    // Backward trace dependencies
                    traceDependencies(stmt, localDefs, mergedSlice, new HashSet<>());
                }
            }
        }

        // Only return slice if sensitive calls exist
        if (foundSensitive) {
            results.add(mergedSlice);
        }

        return results;
    }

    private void traceDependencies(
            Stmt stmt,
            SimpleLocalDefs localDefs,
            SliceResult result,
            Set<Value> visitedValues) {

        for (ValueBox box : stmt.getUseBoxes()) {

            Value value = box.getValue();

            if (!(value instanceof Local))
                continue;

            if (visitedValues.contains(value))
                continue;

            visitedValues.add(value);

            List<Unit> defs = localDefs.getDefsOfAt((Local) value, stmt);

            for (Unit defUnit : defs) {

                result.addUnit(defUnit);

                if (defUnit instanceof Stmt) {
                    traceDependencies(
                            (Stmt) defUnit,
                            localDefs,
                            result,
                            visitedValues);
                }
            }
        }
    }
}