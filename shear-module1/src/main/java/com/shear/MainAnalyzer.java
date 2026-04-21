// package com.shear;

// import com.shear.config.SootConfig;
// import com.shear.callgraph.CallGraphBuilder;
// import com.shear.scanner.EntryPointScanner;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];

//          System.out.println("Analyzing: " + jarPath);

//         // Step 1: Configure Soot
//         SootConfig.initialize(jarPath);

//         // Step 2: Build Call Graph
//         CallGraphBuilder.build();

//         // Step 3: Scan Entry Points
//         EntryPointScanner.scan();
//     }
// }

// package com.shear;

// import com.shear.config.SootConfig;
// import com.shear.purifier2.EntryPointPurifier;
// import com.shear.callgraph.CallGraphBuilder;
// import com.shear.scanner.EntryPointScanner;
// import com.shear.classifier.MethodSummary;

// import soot.Scene;
// import soot.SootMethod;
// import soot.jimple.toolkits.callgraph.CallGraph;

// import java.util.List;
// import java.util.Map;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];
//         System.out.println("Analyzing: " + jarPath);

//         // ==============================
//         // Module 1 - Entry Point Scanning
//         // ==============================

//         System.out.println("\n===== Module 1: Entry Point Scanning =====");

//         // Step 1: Configure Soot
//         SootConfig.initialize(jarPath);

//         // Step 2: Build Call Graph
//         CallGraphBuilder.build();

//         // Step 3: Scan & Classify Entry Points
//         Map<SootMethod, MethodSummary> summaries = EntryPointScanner.scan();

//         // ==============================
//         // Module 2 - Entry Point Purification
//         // ==============================

//         System.out.println("\n===== Module 2: Entry Point Purification =====");

//         // Get Call Graph
//         CallGraph cg = Scene.v().getCallGraph();

//         // Purify entry methods
//         EntryPointPurifier purifier = new EntryPointPurifier(cg);
//         List<SootMethod> purifiedEntries = purifier.purify(summaries);

//         System.out.println("\nFinal Entry Methods After Purification:");

//         for (SootMethod method : purifiedEntries) {
//             System.out.println("Final Entry: " + method.getSignature());
//         }

//         System.out.println("\nTotal Final Entry Methods: " + purifiedEntries.size());
//     }
// }

// package com.shear;

// import com.shear.config.SootConfig;
// import com.shear.purifier2.EntryPointPurifier;
// import com.shear.callgraph.CallGraphBuilder;
// import com.shear.scanner.EntryPointScanner;
// import com.shear.classifier.MethodSummary;
// import com.shear.slicer3.CodeSlicer;
// import com.shear.slicer3.SlicePrinter;
// import com.shear.slicer3.SliceResult;

// import soot.Scene;
// import soot.SootMethod;
// import soot.jimple.toolkits.callgraph.CallGraph;

// import java.util.List;
// import java.util.Map;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];
//         System.out.println("Analyzing: " + jarPath);

//         // ==============================
//         // Module 1 - Entry Point Scanning
//         // ==============================

//         System.out.println("\n===== Module 1: Entry Point Scanning =====");

//         // Step 1: Configure Soot
//         SootConfig.initialize(jarPath);

//         // Step 2: Build Call Graph
//         CallGraphBuilder.build();

//         // Step 3: Scan & Classify Entry Points
//         Map<SootMethod, MethodSummary> summaries = EntryPointScanner.scan();

//         // ==============================
//         // Module 2 - Entry Point Purification
//         // ==============================

//         System.out.println("\n===== Module 2: Entry Point Purification =====");

//         CallGraph cg = Scene.v().getCallGraph();

//         EntryPointPurifier purifier = new EntryPointPurifier(cg);
//         List<SootMethod> purifiedEntries = purifier.purify(summaries);

//         System.out.println("\nFinal Entry Methods After Purification:");

//         for (SootMethod method : purifiedEntries) {
//             System.out.println("Final Entry: " + method.getSignature());
//         }

//         System.out.println("\nTotal Final Entry Methods: " + purifiedEntries.size());

//         // ==============================
//         // Module 3 - Code Slicing
//         // ==============================

//         System.out.println("\n===== Module 3: Code Slicing =====");

//         CodeSlicer slicer = new CodeSlicer();
//         int totalSlices = 0;

//         for (SootMethod entryMethod : purifiedEntries) {
//             System.out.println("==========================================================================================");
//             System.out.println("\nProcessing Entry Method: " + entryMethod.getSignature());

//             List<SliceResult> slices = slicer.sliceMethod(entryMethod);

//             for (SliceResult slice : slices) {
//                 SlicePrinter.printSlice(slice);
//                 totalSlices++;
//             }
//         }
        
//         System.out.println("\nTotal Slices Extracted: " + totalSlices);

//         System.out.println("\n===== Analysis Completed Successfully =====");
//     }
// }

// package com.shear;
// // import java.util.Scanner;

// import com.shear.config.SootConfig;

// import com.shear.purifier2.EntryPointPurifier;

// import com.shear.callgraph.CallGraphBuilder;

// import com.shear.scanner.EntryPointScanner;

// import com.shear.classifier.MethodSummary;

// import com.shear.slicer3.CodeSlicer;
// import com.shear.slicer3.SlicePrinter;
// import com.shear.slicer3.SliceResult;

// import com.shear.ml4.FeatureExtractor;
// import com.shear.ml4.RandomForestPredictor;
// import com.shear.ml4.ModelManager;

// import soot.Scene;
// import soot.SootMethod;
// import soot.jimple.toolkits.callgraph.CallGraph;

// import java.util.List;
// import java.util.Map;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];
//         System.out.println("Analyzing: " + jarPath);

//         try {

//             // ==============================
//             // Load Random Forest Model (Module 4)
//             // ==============================

//             System.out.println("\n===== Loading Random Forest Model =====");
//             ModelManager.loadModel("rf.model");
//             System.out.println("Model Loaded Successfully.");

//             // ==============================
//             // Module 1 - Entry Point Scanning
//             // ==============================

//             System.out.println("\n===== Module 1: Entry Point Scanning =====");

//             SootConfig.initialize(jarPath);
//             CallGraphBuilder.build();
//             Map<SootMethod, MethodSummary> summaries = EntryPointScanner.scan();

//             // ==============================
//             // Module 2 - Entry Point Purification
//             // ==============================

//             System.out.println("\n===== Module 2: Entry Point Purification =====");

//             CallGraph cg = Scene.v().getCallGraph();
//             EntryPointPurifier purifier = new EntryPointPurifier(cg);
//             List<SootMethod> purifiedEntries = purifier.purify(summaries);

//             System.out.println("\nFinal Entry Methods After Purification:");

//             for (SootMethod method : purifiedEntries) {
//                 System.out.println("Final Entry: " + method.getSignature());
//             }

//             System.out.println("\nTotal Final Entry Methods: " + purifiedEntries.size());

//             // ==============================
//             // Module 3 - Code Slicing
//             // ==============================

//             System.out.println("\n===== Module 3: Code Slicing =====");

//             CodeSlicer slicer = new CodeSlicer();
//             int totalSlices = 0;

//             int maliciousCount = 0;
//             int benignCount = 0;

//             for (SootMethod entryMethod : purifiedEntries) {

//                 System.out.println("==========================================================================================");
//                 System.out.println("\nProcessing Entry Method: " + entryMethod.getSignature());

//                 List<SliceResult> slices = slicer.sliceMethod(entryMethod);

//                 for (SliceResult slice : slices) {

//                     // Print slice (Module 3)
//                     SlicePrinter.printSlice(slice);



//                     // ==============================
//                     // Module 4 - Feature Extraction
//                     // ==============================
//                      System.out.println("\n===== Module 4: Feature Extraction =====");

//                    String sliceCode = SlicePrinter.sliceToString(slice);

//                     double[] features =
//                             FeatureExtractor.extractFeatures(sliceCode);

//                     // ==============================
//                     // Module 4 - Random Forest Prediction
//                     // ==============================

//                      System.out.println("\n===== Module 4: Random Forest Prediction =====");

//                     String prediction =
//                             RandomForestPredictor.predict(features);

//                     System.out.println(">> ML Classification Result: " + prediction);

//                     if (prediction.equals("malicious")) {
//                         maliciousCount++;
//                     } else {
//                         benignCount++;
//                     }

//                     totalSlices++;
//                 }
//             }

//             System.out.println("\n==============================");
//             System.out.println("Total Slices Extracted: " + totalSlices);
//             System.out.println("Malicious Slices: " + maliciousCount);
//             System.out.println("Benign Slices: " + benignCount);
//             System.out.println("==============================");

//             // Final Dependency-Level Decision
//             System.out.println("\n===== Final Dependency Verdict =====");

//             if (maliciousCount > 0) {
//                 System.out.println("DEPENDENCY STATUS: MALICIOUS (Suspicious Code Detected)");
//             } else {
//                 System.out.println("DEPENDENCY STATUS: BENIGN");
//             }

//             System.out.println("\n===== Analysis Completed Successfully =====");

//         } catch (Exception e) {
//             System.out.println("Error during analysis:");
//             e.printStackTrace();
//         }
//     }
    
// }




// package com.shear;

// import com.shear.config.SootConfig;
// import com.shear.purifier2.EntryPointPurifier;
// import com.shear.callgraph.CallGraphBuilder;
// import com.shear.scanner.EntryPointScanner;
// import com.shear.classifier.MethodSummary;
// import com.shear.slicer3.CodeSlicer;
// import com.shear.slicer3.SlicePrinter;
// import com.shear.slicer3.SliceResult;

// import com.shear.ml4.FeatureExtractor;
// import com.shear.ml4.ModelManager;
// import com.shear.ml4.RandomForestPredictor;

// import soot.Scene;
// import soot.SootMethod;
// import soot.jimple.toolkits.callgraph.CallGraph;

// import java.util.List;
// import java.util.Map;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];
//         System.out.println("Analyzing: " + jarPath);

//         try {

//             // ==============================
//             // Load ML Model
//             // ==============================
//             System.out.println("\nLoading Random Forest model...");
//             ModelManager.loadModel("rf.model");
//             System.out.println("Model loaded successfully.");

//             // ==============================
//             // Module 1
//             // ==============================
//             SootConfig.initialize(jarPath);
//             CallGraphBuilder.build();
//             Map<SootMethod, MethodSummary> summaries =
//                     EntryPointScanner.scan();

//             // ==============================
//             // Module 2
//             // ==============================
//             CallGraph cg = Scene.v().getCallGraph();
//             EntryPointPurifier purifier =
//                     new EntryPointPurifier(cg);

//             List<SootMethod> purifiedEntries =
//                     purifier.purify(summaries);

//             // ==============================
//             // Module 3 + 4
//             // ==============================
//             CodeSlicer slicer = new CodeSlicer();

//             int maliciousCount = 0;
//             int benignCount = 0;

//             for (SootMethod entryMethod : purifiedEntries) {

//                 List<SliceResult> slices =
//                         slicer.sliceMethod(entryMethod);

//                 for (SliceResult slice : slices) {

//                     String sliceCode =
//                             SlicePrinter.sliceToString(slice);

//                     double[] features =
//                             FeatureExtractor.extractFeatures(sliceCode);

//                     String prediction =
//                             RandomForestPredictor.predict(features);

//                     System.out.println("Slice Prediction: " + prediction);

//                     if (prediction.equals("malicious"))
//                         maliciousCount++;
//                     else
//                         benignCount++;
//                 }
//             }

//             // ==============================
//             // Final Verdict
//             // ==============================
//             System.out.println("\n===============================");
//             System.out.println("Malicious Slices: " + maliciousCount);
//             System.out.println("Benign Slices: " + benignCount);

//             if (maliciousCount > 0)
//                 System.out.println("FINAL RESULT: DEPENDENCY IS MALICIOUS");
//             else
//                 System.out.println("FINAL RESULT: DEPENDENCY IS BENIGN");

//             System.out.println("===============================\n");

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }


//TEMPORARY**********************************)))))))))))))))))))))))))+++++++++++++++++++++++++%%%%%%%%%%%%%%%%%%%%%%%%%%

// package com.shear;

// import com.shear.config.SootConfig;
// import com.shear.purifier2.EntryPointPurifier;
// import com.shear.callgraph.CallGraphBuilder;
// import com.shear.scanner.EntryPointScanner;
// import com.shear.classifier.MethodSummary;
// import com.shear.slicer3.CodeSlicer;
// import com.shear.slicer3.SlicePrinter;
// import com.shear.slicer3.SliceResult;

// import com.shear.ml4.DatasetGenerator;

// import soot.Scene;
// import soot.SootMethod;
// import soot.jimple.toolkits.callgraph.CallGraph;

// import java.util.List;
// import java.util.Map;
// import java.util.Scanner;

// public class MainAnalyzer {

//     public static void main(String[] args) {

//         if (args.length == 0) {
//             System.out.println("Usage: java MainAnalyzer <path-to-jar>");
//             return;
//         }

//         String jarPath = args[0];
//         System.out.println("Analyzing: " + jarPath);

//         try {

//             // ==============================
//             // Module 1 - Entry Point Scanning
//             // ==============================

//             System.out.println("\n===== Module 1: Entry Point Scanning =====");

//             SootConfig.initialize(jarPath);
//             CallGraphBuilder.build();
//             Map<SootMethod, MethodSummary> summaries = EntryPointScanner.scan();

//             // ==============================
//             // Module 2 - Entry Point Purification
//             // ==============================

//             System.out.println("\n===== Module 2: Entry Point Purification =====");

//             CallGraph cg = Scene.v().getCallGraph();
//             EntryPointPurifier purifier = new EntryPointPurifier(cg);
//             List<SootMethod> purifiedEntries = purifier.purify(summaries);

//             System.out.println("\nFinal Entry Methods After Purification:");
//             for (SootMethod method : purifiedEntries) {
//                 System.out.println("Final Entry: " + method.getSignature());
//             }

//             System.out.println("\nTotal Final Entry Methods: " + purifiedEntries.size());

//             // ==============================
//             // Module 3 - Code Slicing
//             // ==============================

//             System.out.println("\n===== Module 3: Code Slicing =====");

//             CodeSlicer slicer = new CodeSlicer();
//             Scanner scanner = new Scanner(System.in);

//             for (SootMethod entryMethod : purifiedEntries) {

//                 System.out.println("=======================================================");
//                 System.out.println("Processing Entry Method: " + entryMethod.getSignature());

//                 List<SliceResult> slices = slicer.sliceMethod(entryMethod);

//                 for (SliceResult slice : slices) {

//                     // Print slice
//                     SlicePrinter.printSlice(slice);

//                     // Ask user to label
//                     System.out.print("Enter label (malicious/benign) or skip: ");
//                     String label = scanner.nextLine().trim().toLowerCase();

//                     if (label.equals("malicious") || label.equals("benign")) {
//                         DatasetGenerator.appendToCSV(slice, label);
//                     } else {
//                         System.out.println("Skipped.");
//                     }
//                 }
//             }

//             System.out.println("\n===== Dataset Collection Completed =====");

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }









package com.shear;

import com.shear.config.SootConfig;
import com.shear.purifier2.EntryPointPurifier;
import com.shear.callgraph.CallGraphBuilder;
import com.shear.scanner.EntryPointScanner;
import com.shear.classifier.MethodSummary;
import com.shear.slicer3.CodeSlicer;
import com.shear.slicer3.SlicePrinter;
import com.shear.slicer3.SliceResult;

// 🔵 ADD THESE IMPORTS (Module 4)
import com.shear.ml4.FeatureExtractor;
import com.shear.ml4.ModelManager;
import com.shear.ml4.RandomForestPredictor;

import soot.Scene;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.CallGraph;

import java.util.List;
import java.util.Map;

public class MainAnalyzer {

    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java MainAnalyzer <path-to-jar>");
            return;
        }

        String jarPath = args[0];
        System.out.println("Analyzing: " + jarPath);

        try {

            // ==============================
            // Module 1 - Entry Point Scanning
            // ==============================

            System.out.println("\n===== Module 1: Entry Point Scanning =====");

            SootConfig.initialize(jarPath);
            CallGraphBuilder.build();
            Map<SootMethod, MethodSummary> summaries = EntryPointScanner.scan();

            // ==============================
            // Module 2 - Entry Point Purification
            // ==============================

            System.out.println("\n===== Module 2: Entry Point Purification =====");

            CallGraph cg = Scene.v().getCallGraph();
            EntryPointPurifier purifier = new EntryPointPurifier(cg);
            List<SootMethod> purifiedEntries = purifier.purify(summaries);

            System.out.println("\nFinal Entry Methods After Purification:");

            for (SootMethod method : purifiedEntries) {
                System.out.println("Final Entry: " + method.getSignature());
            }

            System.out.println("\nTotal Final Entry Methods: " + purifiedEntries.size());

            // ==============================
            // Module 3 - Code Slicing
            // ==============================

            System.out.println("\n===== Module 3: Code Slicing =====");

            CodeSlicer slicer = new CodeSlicer();
            int totalSlices = 0;

            // 🔵 ADD THESE COUNTERS (Module 4)
            int maliciousCount = 0;
            int benignCount = 0;

            // 🔵 LOAD MODEL BEFORE PREDICTION
            System.out.println("\n===== Module 4: ML Classification =====");
            ModelManager.loadModel("shear-module1/src/main/java/resources/rf.model");
            System.out.println("Random Forest Model Loaded Successfully.");

            for (SootMethod entryMethod : purifiedEntries) {

                System.out.println("==========================================================================================");
                System.out.println("\nProcessing Entry Method: " + entryMethod.getSignature());

                List<SliceResult> slices = slicer.sliceMethod(entryMethod);

                for (SliceResult slice : slices) {

                    // Existing print (unchanged)
                    SlicePrinter.printSlice(slice);

                    totalSlices++;

                    // 🔵 NEW: Convert slice to string
                    String sliceCode =
                            SlicePrinter.sliceToString(slice);

                    // 🔵 NEW: Extract features
                    double[] features =
                            FeatureExtractor.extractFeatures(sliceCode);

                    // 🔵 NEW: Predict
                    String prediction =
                            RandomForestPredictor.predict(features);

                    System.out.println(">> ML Prediction: " + prediction);

                    if (prediction.equals("malicious"))
                        maliciousCount++;
                    else
                        benignCount++;
                }
            }

            System.out.println("\nTotal Slices Extracted: " + totalSlices);

            // 🔵 FINAL VERDICT
            System.out.println("\n===== Final ML Verdict =====");
            System.out.println("Malicious Slices: " + maliciousCount);
            System.out.println("Benign Slices: " + benignCount);

            if (maliciousCount > 0)
                System.out.println("FINAL RESULT: DEPENDENCY IS MALICIOUS");
            else
                System.out.println("FINAL RESULT: DEPENDENCY IS BENIGN");

            System.out.println("\n===== Analysis Completed Successfully =====");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}