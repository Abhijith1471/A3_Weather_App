package com.example.weatherapp.models;

public class WeatherData {
    private String locationName;
    private double temperatureCelsius;
    private double temperatureFahrenheit;
    private String conditionDescription;
    private double feelsLikeCelsius;
    private double feelsLikeFahrenheit;

    private int humidity;
    private double windKph;
    private double uv;

    public WeatherData(String locationName,
            double temperatureCelsius,
            double temperatureFahrenheit,
            String conditionDescription,
            double feelsLikeCelsius,
            double feelsLikeFahrenheit,
            int humidity,
            double windKph,
            double uv) {
        this.locationName = locationName;
        this.temperatureCelsius = temperatureCelsius;
        this.temperatureFahrenheit = temperatureFahrenheit;
        this.conditionDescription = conditionDescription;
        this.feelsLikeCelsius = feelsLikeCelsius;
        this.feelsLikeFahrenheit = feelsLikeFahrenheit;
        this.humidity = humidity;
        this.windKph = windKph;
        this.uv = uv;
    }

    public String getLocationName() {
        return locationName;
    }

    public double getTemperatureCelsius() {
        return temperatureCelsius;
    }

    public double getTemperatureFahrenheit() {
        return temperatureFahrenheit;
    }

    public String getConditionDescription() {
        return conditionDescription;
    }

    public double getFeelsLikeCelsius() {
        return feelsLikeCelsius;
    }

    public double getFeelsLikeFahrenheit() {
        return feelsLikeFahrenheit;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindKph() {
        return windKph;
    }

    public double getUv() {
        return uv;
    }
}
