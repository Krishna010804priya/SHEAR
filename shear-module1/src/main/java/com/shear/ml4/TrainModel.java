//TEMPERARY...............FILE=========================

package com.shear.ml4;

public class TrainModel {

    public static void main(String[] args) {

        try {

            String datasetPath = "src/main/java/com/shear/dataset/dataset.csv";
            String modelPath = "rf.model";

            RandomForestTrainer.train(datasetPath, modelPath);

            System.out.println("Training Completed Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


// package com.shear.ml4;

// import weka.classifiers.trees.RandomForest;
// import weka.classifiers.Evaluation;
// import weka.core.Instances;
// import weka.core.converters.ConverterUtils.DataSource;
// import weka.core.SerializationHelper;

// import java.util.Random;

// public class TrainModel {

//     public static void main(String[] args) {

//         try {

//             String datasetPath =
//                     "src/main/java/com/shear/dataset/dataset.csv";

//             String modelPath = "rf.model";

//             // Load dataset
//             DataSource source = new DataSource(datasetPath);
//             Instances data = source.getDataSet();

//             // Set class attribute (last column)
//             data.setClassIndex(data.numAttributes() - 1);

//             // Create Random Forest
//             RandomForest rf = new RandomForest();
//             rf.setNumIterations(100);

//             // Train model
//             rf.buildClassifier(data);

//             // Evaluate using 10-fold cross validation
//             Evaluation eval = new Evaluation(data);
//             eval.crossValidateModel(rf, data, 10, new Random(1));

//             System.out.println("\n===== Model Evaluation =====");
//             System.out.println("Accuracy: " +
//                     String.format("%.2f%%",
//                             (1 - eval.errorRate()) * 100));

//             System.out.println(eval.toSummaryString());

//             // Save model
//             SerializationHelper.write(modelPath, rf);

//             System.out.println("Model saved at: " + modelPath);
//             System.out.println("Training Completed Successfully!");

//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }
// }