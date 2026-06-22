package com.weather.weatheraggregator.dto;

public class WeatherResponse {

    private String city;
    private String condition;
    private double temperature;
    private int humidity;

    public WeatherResponse() {
    }

    public WeatherResponse(String city, String condition,
                           double temperature, int humidity) {
        this.city = city;
        this.condition = condition;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
}