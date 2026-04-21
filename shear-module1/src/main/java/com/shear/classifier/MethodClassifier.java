package com.shear.classifier;

import com.shear.util.SensitiveAPIs;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.*;

import java.util.*;

public class MethodClassifier {

    private static final Map<SootMethod, MethodSummary> cache = new HashMap<>();

    public static MethodSummary classify(SootMethod method) {

        // Return cached result if already analyzed
        if (cache.containsKey(method))
            return cache.get(method);

        // If method is not concrete → TYPE3
        if (!method.isConcrete()) {
            MethodSummary summary = new MethodSummary(MethodType.TYPE3);
            cache.put(method, summary);
            return summary;
        }

        boolean foundSensitive = false;
        boolean dependsOnParam = false;

        Set<SootMethod> visited = new HashSet<>();
        Queue<SootMethod> worklist = new LinkedList<>();
        worklist.add(method);

        CallGraph cg = Scene.v().getCallGraph();

        while (!worklist.isEmpty()) {

            SootMethod current = worklist.poll();

            if (visited.contains(current))
                continue;

            visited.add(current);

            if (!current.isConcrete())
                continue;

            try {
                Body body = current.retrieveActiveBody();

                for (Unit unit : body.getUnits()) {

                    // ===============================
                    // Case 1: Direct Invoke Statement
                    // ===============================
                    if (unit instanceof InvokeStmt) {

                        InvokeExpr invokeExpr =
                                ((InvokeStmt) unit).getInvokeExpr();

                        if (isSensitive(invokeExpr)) {

                            foundSensitive = true;

                            // 🔥 Category Logging
                            logCategory(method, invokeExpr);

                            // Check parameter dependency
                            for (Value arg : invokeExpr.getArgs()) {

                                if (arg instanceof Local) {

                                    if (isParameter((Local) arg, method)) {
                                        dependsOnParam = true;
                                    }
                                }
                            }
                        }
                    }

                    // ===============================
                    // Case 2: Assignment with Invoke
                    // ===============================
                    if (unit instanceof AssignStmt) {

                        AssignStmt assign = (AssignStmt) unit;

                        if (assign.getRightOp() instanceof InvokeExpr) {

                            InvokeExpr invokeExpr =
                                    (InvokeExpr) assign.getRightOp();

                            if (isSensitive(invokeExpr)) {

                                foundSensitive = true;

                                // 🔥 Category Logging
                                logCategory(method, invokeExpr);

                                // Check parameter dependency
                                for (Value arg : invokeExpr.getArgs()) {

                                    if (arg instanceof Local) {

                                        if (isParameter((Local) arg, method)) {
                                            dependsOnParam = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // ===============================
                // Traverse Call Graph
                // ===============================
                Iterator<Edge> edges = cg.edgesOutOf(current);

                while (edges.hasNext()) {
                    Edge edge = edges.next();
                    worklist.add(edge.getTgt().method());
                }

            } catch (Exception ignored) {}
        }

        // ===============================
        // Final Classification
        // ===============================
        MethodType type;

        if (!foundSensitive)
            type = MethodType.TYPE3;
        else if (dependsOnParam)
            type = MethodType.TYPE2;
        else
            type = MethodType.TYPE1;

        MethodSummary summary = new MethodSummary(type);
        cache.put(method, summary);

        return summary;
    }

    // ===============================
    // Check Sensitive API
    // ===============================
    private static boolean isSensitive(InvokeExpr expr) {

        String signature = expr.getMethod().getSignature();
        return SensitiveAPIs.isSensitive(signature);
    }

    // ===============================
    // Detect Parameter Dependency
    // ===============================
    private static boolean isParameter(Local local,
                                       SootMethod entryMethod) {

        try {
            Body body = entryMethod.retrieveActiveBody();

            for (Local param : body.getParameterLocals()) {
                if (param.equals(local))
                    return true;
            }

        } catch (Exception ignored) {}

        return false;
    }

    // ===============================
    // Category Logging Helper
    // ===============================
    private static void logCategory(SootMethod method,
                                    InvokeExpr invokeExpr) {

        String signature = invokeExpr.getMethod().getSignature();
        SensitiveAPIs.Category category =
                SensitiveAPIs.getCategory(signature);

        // System.out.println("Method: " + method.getSignature());
        System.out.println("   Sensitive Category Detected: " + category);
        // System.out.println();
    }
}
