package com.shear.ml4;

import weka.classifiers.Classifier;
import weka.core.SerializationHelper;

public class ModelManager {

    private static Classifier model;

    public static void loadModel(String path) throws Exception {
        model = (Classifier) SerializationHelper.read(path);
    }

    public static Classifier getModel() {
        return model;
    }
}