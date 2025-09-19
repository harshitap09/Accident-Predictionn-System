package com.jia.accidentprediction.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "accident_data")
public class AccidentData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double latitude;
    private double longitude;

    private String timestamp;

    private String weatherCondition;
    private String roadCondition;
    @Column(name = "severe")
    private boolean severe;

    // --- Constructors ---
    public AccidentData() {
    }

    public AccidentData(double latitude, double longitude, String timestamp,
                        String weatherCondition, String roadCondition, boolean severe) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
        this.weatherCondition = weatherCondition;
        this.roadCondition = roadCondition;
        this.severe = severe;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }

    public void setWeatherCondition(String weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public String getRoadCondition() {
        return roadCondition;
    }

    public void setRoadCondition(String roadCondition) {
        this.roadCondition = roadCondition;
    }

    public boolean isSevere() {
        return severe;
    }

    public void setSevere(boolean severe) {
        this.severe = severe;
    }
}
