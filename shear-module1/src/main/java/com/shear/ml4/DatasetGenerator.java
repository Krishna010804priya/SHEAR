package com.shear.ml4;

import com.shear.slicer3.SlicePrinter;
import com.shear.slicer3.SliceResult;

import java.io.FileWriter;
import java.io.IOException;

public class DatasetGenerator {

    private static final String DATASET_PATH =
            "shear-module1/src/main/java/com/shear/dataset/dataset.csv";

    public static void appendToCSV(SliceResult slice, String label) {

        try {

            String sliceCode =
                    SlicePrinter.sliceToString(slice);

            double[] features =
                    FeatureExtractor.extractFeatures(sliceCode);

            FileWriter writer =
                    new FileWriter(DATASET_PATH, true);

            for (double feature : features) {
                writer.append(String.valueOf((int) feature));
                writer.append(",");
            }

            writer.append(label);
            writer.append("\n");

            writer.close();

            System.out.println("Row added to dataset.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
