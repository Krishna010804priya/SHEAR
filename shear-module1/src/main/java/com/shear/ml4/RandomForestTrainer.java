// package com.shear.ml4;

// import weka.classifiers.trees.RandomForest;
// import weka.core.Instances;
// import weka.core.converters.ConverterUtils.DataSource;
// import weka.core.SerializationHelper;

// public class RandomForestTrainer {

//     public static void train(String datasetPath, String modelPath) throws Exception {

//         DataSource source = new DataSource(datasetPath);
//         Instances data = source.getDataSet();

//         data.setClassIndex(data.numAttributes() - 1);

//         RandomForest rf = new RandomForest();
//         // rf.setNumTrees(100);

//         rf.buildClassifier(data);

//         SerializationHelper.write(modelPath, rf);

//         System.out.println("Model trained and saved at: " + modelPath);
//     }
// }

// package com.shear.ml4;

// import weka.classifiers.trees.RandomForest;
// import weka.classifiers.Evaluation;
// import weka.core.Instances;
// import weka.core.converters.ConverterUtils.DataSource;
// import weka.core.SerializationHelper;

// import java.util.Random;

// public class RandomForestTrainer {

//     public static void train(String datasetPath, String modelPath) throws Exception {

//         DataSource source = new DataSource(datasetPath);
//         Instances data = source.getDataSet();

//         data.setClassIndex(data.numAttributes() - 1);

//         RandomForest rf = new RandomForest();
       
//         // increase trees
//         rf.setNumIterations(300);

//         // increase features considered at each split
//         rf.setNumFeatures(5);

//         // set max depth (controls overfitting)
//         rf.setMaxDepth(15);

//         // optional seed for stability
//         rf.setSeed(1);
//         // rf.setMaxDepth(10);

//         rf.buildClassifier(data);

//         // Evaluate using 10-fold cross validation
//         Evaluation eval = new Evaluation(data);
//         eval.crossValidateModel(rf, data, 10, new Random(1));

//         System.out.println("\n===== Model Evaluation =====");
//         System.out.println("Accuracy: " +
//                 String.format("%.2f%%",
//                         (1 - eval.errorRate()) * 100));

//         System.out.println(eval.toSummaryString());

//         // Save model
//         SerializationHelper.write(modelPath, rf);

//         System.out.println("Model saved at: " + modelPath);
//     }
// }




// package com.shear.ml4;

// import weka.classifiers.trees.RandomForest;
// import weka.classifiers.Evaluation;
// import weka.core.Instances;
// import weka.core.converters.ConverterUtils.DataSource;
// import weka.core.SerializationHelper;
// import weka.filters.supervised.instance.ClassBalancer;
// import weka.filters.Filter;

// import java.util.Random;

// public class RandomForestTrainer {

//     public static void train(String datasetPath, String modelPath) throws Exception {

//         // ==============================
//         // Load Dataset
//         // ==============================
//         DataSource source = new DataSource(datasetPath);
//         Instances data = source.getDataSet();

//         data.setClassIndex(data.numAttributes() - 1);

//         // ==============================
//         // Balance Classes (Important!)
//         // ==============================
//         ClassBalancer balancer = new ClassBalancer();
//         balancer.setInputFormat(data);
//         Instances balancedData = Filter.useFilter(data, balancer);

//         // ==============================
//         // Configure Random Forest
//         // ==============================
//         RandomForest rf = new RandomForest();

//         rf.setNumIterations(400);      // More trees = more stable
//         rf.setMaxDepth(0);             // 0 = unlimited depth (let RF decide)
//         rf.setSeed(1);

//         // Let Weka auto-select number of features
//         rf.setNumFeatures(0);

//         // ==============================
//         // Train Model
//         // ==============================
//         rf.buildClassifier(balancedData);

//         // ==============================
//         // Evaluate Model
//         // ==============================
//         Evaluation eval = new Evaluation(balancedData);
//         eval.crossValidateModel(rf, balancedData, 10, new Random(1));
//         // eval.crossValidateModel(rf, balancedData, 10, new Random(1));

//         System.out.println("\n===== Model Evaluation =====");
//         System.out.println("Accuracy: " +
//                 String.format("%.2f%%",
//                         (1 - eval.errorRate()) * 100));

//         System.out.println(eval.toSummaryString());

//         // Print confusion matrix
//         System.out.println("Confusion Matrix:");
//         System.out.println(eval.toMatrixString());

//         // Print precision/recall per class
//         System.out.println("Detailed Class Statistics:");
//         System.out.println(eval.toClassDetailsString());

//         // ==============================
//         // Save Model
//         // ==============================
//         SerializationHelper.write(modelPath, rf);

//         System.out.println("Model saved at: " + modelPath);
//     }
// }



package com.shear.ml4;

import weka.classifiers.trees.RandomForest;
import weka.classifiers.Evaluation;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;
import weka.core.SerializationHelper;
import weka.filters.supervised.instance.ClassBalancer;
import weka.filters.Filter;

import java.util.Random;

public class RandomForestTrainer {

    public static void train(String datasetPath, String modelPath) throws Exception {

        // ==============================
        // Load Dataset
        // ==============================
        DataSource source = new DataSource(datasetPath);
        Instances data = source.getDataSet();

        data.setClassIndex(data.numAttributes() - 1);

        // ==============================
        // Balance Classes
        // ==============================
        ClassBalancer balancer = new ClassBalancer();
        balancer.setInputFormat(data);
        Instances balancedData = Filter.useFilter(data, balancer);

        // ==============================
        // Configure Random Forest
        // ==============================
        RandomForest rf = new RandomForest();

        rf.setNumIterations(400);
        rf.setMaxDepth(0);
        rf.setSeed(1);
        rf.setNumFeatures(0);

        // ==============================
        // Train Model
        // ==============================
        rf.buildClassifier(balancedData);

        // ==============================
        // Evaluate Model
        // ==============================
        Evaluation eval = new Evaluation(balancedData);
        eval.crossValidateModel(rf, balancedData, 10, new Random(1));

        double accuracy =
                (1 - eval.errorRate()) * 100;

        System.out.println("\n===== Model Evaluation =====");
        System.out.println("Accuracy: " +
                String.format("%.2f%%", accuracy));

        System.out.println(eval.toSummaryString());

        System.out.println("Confusion Matrix:");
        System.out.println(eval.toMatrixString());

        System.out.println("Detailed Class Statistics:");
        System.out.println(eval.toClassDetailsString());

        // ==============================
        // Generate Accuracy Chart
        // ==============================
        AccuracyChartGenerator.generate();

        // ==============================
        // Save Model
        // ==============================
        SerializationHelper.write(modelPath, rf);

        System.out.println("Model saved at: " + modelPath);
    }
}