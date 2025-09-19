package com.jia.accidentprediction.ml;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Preprocessor {

    private final Map<String, Integer> roadConditionMap = new HashMap<>();
    private final Map<String, Integer> weatherConditionMap = new HashMap<>();

    public int getRoadConditionCode(String condition) {
        return roadConditionMap.computeIfAbsent(condition.trim(), k -> roadConditionMap.size());
    }

    public int getWeatherConditionCode(String condition) {
        return weatherConditionMap.computeIfAbsent(condition.trim(), k -> weatherConditionMap.size());
    }


    public static class Dataset {
        public double[][] features;
        public int[] labels;
    }

    private LocalDateTime parseTime(String timeStr) {
        timeStr = timeStr.replace("\"", "").trim();
        List<DateTimeFormatter> formatters = Arrays.asList(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );

        for (DateTimeFormatter formatter : formatters) {
            try {
                return LocalDateTime.parse(timeStr, formatter);
            } catch (DateTimeParseException ignored) {}
        }

        throw new DateTimeParseException("Unrecognized time format: ", timeStr, 0);
    }

    public Dataset load(String filePath) throws IOException, CsvValidationException {
        List<double[]> featureList = new ArrayList<>();
        List<Integer> labelList = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] row;
            reader.readNext(); // skip header

            while ((row = reader.readNext()) != null) {
                if (row.length < 7) continue;

                double latitude = Double.parseDouble(row[1]);
                double longitude = Double.parseDouble(row[2]);
                String roadCondition = row[3].replace("\"", "").trim();
                boolean severe = Boolean.parseBoolean(row[4].trim());
                String timeStr = row[5];
                String weatherCondition = row[6].replace("\"", "").trim();

                int roadCode = roadConditionMap.computeIfAbsent(roadCondition, k -> roadConditionMap.size());
                int weatherCode = weatherConditionMap.computeIfAbsent(weatherCondition, k -> weatherConditionMap.size());

                // Robust time parsing
                LocalDateTime dateTime = parseTime(timeStr);
                int hour = dateTime.getHour();
                int dayOfWeek = dateTime.getDayOfWeek().getValue(); // 1 = Monday, 7 = Sunday

                featureList.add(new double[]{
                        latitude,
                        longitude,
                        roadCode,
                        hour,
                        dayOfWeek,
                        weatherCode
                });

                labelList.add(severe ? 1 : 0);
            }
        }

        double[][] features = featureList.toArray(new double[0][]);
        int[] labels = labelList.stream().mapToInt(Integer::intValue).toArray();

        Dataset dataset = new Dataset();
        dataset.features = features;
        dataset.labels = labels;

        return dataset;
    }
}
