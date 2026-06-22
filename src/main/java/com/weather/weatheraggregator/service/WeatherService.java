package com.weather.weatheraggregator.service;

import com.weather.weatheraggregator.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public WeatherResponse getWeather(String city) {

        String url = apiUrl +
                "?q=" + city +
                "&appid=" + apiKey +
                "&units=metric";

        Map response = restTemplate.getForObject(url, Map.class);

        Map main = (Map) response.get("main");

        double temperature =
                Double.parseDouble(main.get("temp").toString());

        int humidity =
                Integer.parseInt(main.get("humidity").toString());

        java.util.List weatherList =
                (java.util.List) response.get("weather");

        Map weather =
                (Map) weatherList.get(0);

        String condition =
                weather.get("description").toString();

        String cityName =
                response.get("name").toString();

        return new WeatherResponse(
                cityName,
                condition,
                temperature,
                humidity
        );
    }
}
