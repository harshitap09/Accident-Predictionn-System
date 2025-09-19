package com.jia.accidentprediction.ml;

import smile.classification.LogisticRegression;
import smile.validation.metric.Accuracy;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;

public class Trainer {

    public static void main(String[] args) {
        try {
            // Load and preprocess the data
            Preprocessor preprocessor = new Preprocessor();
            Preprocessor.Dataset dataset = preprocessor.load("src/main/resources/accident_data.csv");

            // Split dataset
            int total = dataset.features.length;
            int trainSize = (int) (0.8 * total);
            int[] indices = new int[total];
            for (int i = 0; i < total; i++) indices[i] = i;
            java.util.Collections.shuffle(Arrays.asList(indices));

            double[][] trainFeatures = new double[trainSize][];
            int[] trainLabels = new int[trainSize];
            double[][] testFeatures = new double[total - trainSize][];
            int[] testLabels = new int[total - trainSize];

            for (int i = 0; i < trainSize; i++) {
                trainFeatures[i] = dataset.features[indices[i]];
                trainLabels[i] = dataset.labels[indices[i]];
            }
            for (int i = trainSize; i < total; i++) {
                testFeatures[i - trainSize] = dataset.features[indices[i]];
                testLabels[i - trainSize] = dataset.labels[indices[i]];
            }

            // Train
            LogisticRegression model = LogisticRegression.fit(trainFeatures, trainLabels);

            // Predict
            int[] predictedTrain = Arrays.stream(trainFeatures).map(model::predict).mapToInt(i -> i).toArray();
            int[] predictedTest = Arrays.stream(testFeatures).map(model::predict).mapToInt(i -> i).toArray();

            // Accuracy
            double accTrain = Accuracy.of(trainLabels, predictedTrain);
            double accTest = Accuracy.of(testLabels, predictedTest);

            System.out.println("Training Accuracy: " + accTrain);
            System.out.println("Test Accuracy: " + accTest);

            // Show chart
            showAccuracyChart(accTrain, accTest);

            // Save the trained model
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/main/resources/model.ser"))) {
                oos.writeObject(model);
                System.out.println("Model saved successfully!");
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showAccuracyChart(double trainAcc, double testAcc) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(trainAcc, "Accuracy", "Training");
        dataset.addValue(testAcc, "Accuracy", "Test");

        JFreeChart chart = ChartFactory.createBarChart(
                "Model Accuracy",
                "Dataset",
                "Accuracy",
                dataset
        );

        JFrame frame = new JFrame("Accuracy Chart");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new ChartPanel(chart));
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
