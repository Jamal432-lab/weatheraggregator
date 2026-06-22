package com.weather.weatheraggregator.controller;

import com.weather.weatheraggregator.dto.WeatherResponse;
import com.weather.weatheraggregator.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather/{city}")
    public WeatherResponse getWeather(
            @PathVariable String city) {

        return weatherService.getWeather(city);
    }
}