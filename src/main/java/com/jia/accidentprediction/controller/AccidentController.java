package com.jia.accidentprediction.controller;

import com.jia.accidentprediction.ml.Predictor;
import com.jia.accidentprediction.ml.Preprocessor;
import com.jia.accidentprediction.model.AccidentData;
import com.jia.accidentprediction.model.PredictionRequest;
import com.jia.accidentprediction.service.AccidentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/accidents")
@CrossOrigin(origins = "*")
public class AccidentController {

    @Autowired
    private final AccidentService accidentService;

    public AccidentController(AccidentService accidentService) {
        this.accidentService = accidentService;
    }

    @PostMapping("/save")
    public AccidentData save(@RequestBody AccidentData data) {
        return accidentService.saveAccident(data);
    }

    @GetMapping
    public List<AccidentData> getAll() {
        return accidentService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccidentData> getAccidentById(@PathVariable Long id) {
        return accidentService.getAccidentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @GetMapping("/recent")
    public List<AccidentData> getRecentAccidents(@RequestParam(defaultValue = "5") int limit) {
        return accidentService.getRecentAccidents(limit);
    }

    @GetMapping("/by-severity")
    public List<AccidentData> getBySeverity(@RequestParam boolean level) {
        return accidentService.getBySeverity(level);
    }

    @GetMapping("/by-date")
    public List<AccidentData> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return accidentService.getByDateRange(from, to);
    }

    @DeleteMapping("/all")
    public ResponseEntity<String> deleteAll() {
        accidentService.deleteAll();
        return ResponseEntity.ok("All accident records have been deleted.");
    }


    @PostMapping("/predict")
    public ResponseEntity<String> predict(@RequestBody PredictionRequest request) {
        try {
            // Parse time
            LocalDateTime dateTime = LocalDateTime.parse(request.time);
            int hour = dateTime.getHour();
            int dayOfWeek = dateTime.getDayOfWeek().getValue();

            // Encode conditions (reuse logic from Preprocessor)
            Preprocessor preprocessor = new Preprocessor();
            int roadCode = preprocessor.getRoadConditionCode(request.roadCondition);
            int weatherCode = preprocessor.getWeatherConditionCode(request.weatherCondition);

            // Build feature vector
            double[] features = {
                    request.latitude,
                    request.longitude,
                    roadCode,
                    hour,
                    dayOfWeek,
                    weatherCode
            };

            // Predict
            Predictor predictor = new Predictor();
            int prediction = predictor.predict(features);

            // Interpret prediction
            String message = (prediction == 1)
                    ? " High likelihood of a SEVERE ACCIDENT. Please proceed with EXTREME Caution."
                    : " Low likelihood of a severe accident. Roads are relatively SAFE.";

            return ResponseEntity.ok(message);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong while predicting accident severity.");
        }
    }

}
