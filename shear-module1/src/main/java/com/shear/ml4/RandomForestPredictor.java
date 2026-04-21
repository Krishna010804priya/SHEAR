// package com.shear.ml4;

// import weka.classifiers.Classifier;
// import weka.core.*;

// import java.util.ArrayList;

// public class RandomForestPredictor {

//     public static String predict(double[] features) throws Exception {

//         Classifier rf = ModelManager.getModel();

//         ArrayList<Attribute> attributes = new ArrayList<>();

//         attributes.add(new Attribute("commandExec"));
//         attributes.add(new Attribute("networkCall"));
//         attributes.add(new Attribute("ioCall"));
//         attributes.add(new Attribute("cryptoCall"));
//         attributes.add(new Attribute("dynamicCall"));
//         attributes.add(new Attribute("reflectionUsed"));
//         attributes.add(new Attribute("obfuscationScore"));
//         attributes.add(new Attribute("externalURL"));

//         ArrayList<String> classValues = new ArrayList<>();
//         classValues.add("benign");
//         classValues.add("malicious");

//         attributes.add(new Attribute("class", classValues));

//         Instances dataset =
//                 new Instances("Test", attributes, 0);

//         dataset.setClassIndex(dataset.numAttributes() - 1);

//         DenseInstance instance =
//                 new DenseInstance(dataset.numAttributes());

//         instance.setDataset(dataset);

//         for (int i = 0; i < features.length; i++)
//             instance.setValue(i, features[i]);

//         double result = rf.classifyInstance(instance);

//         return classValues.get((int) result);
//     }
// }



package com.shear.ml4;

import weka.classifiers.Classifier;
import weka.core.*;

import java.util.ArrayList;

public class RandomForestPredictor {

    public static String predict(double[] features) throws Exception {

        Classifier rf = ModelManager.getModel();

        // Create attributes EXACTLY matching training dataset
        ArrayList<Attribute> attributes = new ArrayList<>();

        attributes.add(new Attribute("commandExecCount"));
        attributes.add(new Attribute("processBuilderCount"));
        attributes.add(new Attribute("networkCount"));
        attributes.add(new Attribute("fileIOCount"));
        attributes.add(new Attribute("cryptoCount"));
        attributes.add(new Attribute("reflectionCount"));
        attributes.add(new Attribute("obfuscationScore"));
        attributes.add(new Attribute("totalSensitive"));
        attributes.add(new Attribute("invokeCount"));
        attributes.add(new Attribute("sliceLength"));

        ArrayList<String> classValues = new ArrayList<>();
        classValues.add("benign");
        classValues.add("malicious");

        attributes.add(new Attribute("class", classValues));

        Instances dataset = new Instances("TestInstance", attributes, 0);
        dataset.setClassIndex(dataset.numAttributes() - 1);

        Instance instance = new DenseInstance(dataset.numAttributes());
        instance.setDataset(dataset);

        for (int i = 0; i < features.length; i++) {
            instance.setValue(i, features[i]);
        }

        double result = rf.classifyInstance(instance);

        return classValues.get((int) result);
    }
}