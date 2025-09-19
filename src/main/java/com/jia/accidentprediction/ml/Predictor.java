package com.jia.accidentprediction.ml;

import smile.classification.LogisticRegression;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Predictor {

    private static LogisticRegression model;

    static {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/main/resources/model.ser"))) {
            model = (LogisticRegression) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int predict(double[] features) {
        if (model == null) throw new IllegalStateException("Model not loaded properly");
        return model.predict(features);
    }
}
