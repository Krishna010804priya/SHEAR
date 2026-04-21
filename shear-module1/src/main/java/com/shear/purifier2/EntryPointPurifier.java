package com.shear.purifier2;

import com.shear.classifier.MethodSummary;
import com.shear.classifier.MethodType;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;

import java.util.*;

public class EntryPointPurifier {

    private final CallGraph callGraph;

    public EntryPointPurifier(CallGraph callGraph) {
        this.callGraph = callGraph;
    }

    /**
     * Purify entry methods:
     * Keep all TYPE-1
     * Remove TYPE-2 if reachable from any TYPE-1
     */
    public List<SootMethod> purify(Map<SootMethod, MethodSummary> summaries) {

        List<SootMethod> type1Methods = new ArrayList<>();
        List<SootMethod> type2Methods = new ArrayList<>();

        // Separate Type-1 and Type-2
        for (Map.Entry<SootMethod, MethodSummary> entry : summaries.entrySet()) {

            MethodType type = entry.getValue().getType();

            if (type == MethodType.TYPE1) {
                type1Methods.add(entry.getKey());
            } else if (type == MethodType.TYPE2) {
                type2Methods.add(entry.getKey());
            }
        }

        List<SootMethod> finalEntries = new ArrayList<>(type1Methods);

        // Check Type-2 reachability
        for (SootMethod type2 : type2Methods) {

            boolean reachableFromType1 = false;

            for (SootMethod type1 : type1Methods) {
                if (isReachable(type1, type2)) {
                    reachableFromType1 = true;
                    break;
                }
            }

            if (!reachableFromType1) {
                finalEntries.add(type2);
            }
        }

        return finalEntries;
    }

    /**
     * BFS reachability check in Call Graph
     */
    private boolean isReachable(SootMethod source, SootMethod target) {

        Set<SootMethod> visited = new HashSet<>();
        Queue<SootMethod> queue = new LinkedList<>();

        queue.add(source);
        visited.add(source);

        while (!queue.isEmpty()) {

            SootMethod current = queue.poll();

            if (current.equals(target)) {
                return true;
            }

            Iterator<Edge> edges = callGraph.edgesOutOf(current);

            while (edges.hasNext()) {
                SootMethod callee = edges.next().tgt();

                if (!visited.contains(callee)) {
                    visited.add(callee);
                    queue.add(callee);
                }
            }
        }

        return false;
    }
}
