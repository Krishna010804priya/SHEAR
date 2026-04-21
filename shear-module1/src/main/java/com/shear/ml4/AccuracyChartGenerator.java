package com.shear.ml4;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.*;
import java.io.File;

public class AccuracyChartGenerator {

    public static void generate() {

        try {

            DefaultCategoryDataset dataset =
                    new DefaultCategoryDataset();

            dataset.addValue(74, "Accuracy", "80 Rows");
            dataset.addValue(87, "Accuracy", "120 Rows");

            JFreeChart chart =
                    ChartFactory.createLineChart(
                            "Model Accuracy Improvement",
                            "Dataset Size",
                            "Accuracy (%)",
                            dataset,
                            PlotOrientation.VERTICAL,
                            false,
                            true,
                            false
                    );

            CategoryPlot plot = chart.getCategoryPlot();

            // Clean white background
            plot.setBackgroundPaint(Color.WHITE);
            plot.setRangeGridlinesVisible(false);

            // Reduce Y-axis range to focus improvement
            NumberAxis rangeAxis = (NumberAxis) plot.getRangeAxis();
            rangeAxis.setRange(60, 95);

            // Style line
            LineAndShapeRenderer renderer =
                    (LineAndShapeRenderer) plot.getRenderer();

            renderer.setSeriesPaint(0, new Color(0, 102, 204));
            renderer.setSeriesStroke(0, new BasicStroke(3.5f));
            renderer.setDefaultShapesVisible(true);
            renderer.setDefaultShapesFilled(true);

            chart.setBackgroundPaint(Color.WHITE);

            File file = new File("accuracy_chart.png");
            ChartUtils.saveChartAsPNG(file, chart, 650, 400);

            System.out.println("Clean compact accuracy graph saved.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}