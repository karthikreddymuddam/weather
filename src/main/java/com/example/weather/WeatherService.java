package com.example.weather;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    
    private final String API_KEY = "656d0d9511d67b3f4ba295688a1b1acd";
    private final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    private final String FORECAST_URL = "https://api.openweathermap.org/data/2.5/forecast";
    
    private final RestTemplate restTemplate = new RestTemplate();
    
    public WeatherResponse getWeatherByCity(String city, String country) {
        try {
            String query = city;
            if (country != null && !country.isEmpty()) {
                query += "," + country;
            }
            
            String url = BASE_URL + "?q=" + query + "&appid=" + API_KEY + "&units=metric";
            
            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            return response;
        } catch (Exception e) {
            System.out.println("Error fetching weather: " + e.getMessage());
            return null;
        }
    }
    
    public WeatherData getWeatherForecast(String city, String country) {
        try {
            String query = city;
            if (country != null && !country.isEmpty()) {
                query += "," + country;
            }
            
            String url = FORECAST_URL + "?q=" + query + "&appid=" + API_KEY + "&units=metric";
            
            WeatherData response = restTemplate.getForObject(url, WeatherData.class);
            return response;
        } catch (Exception e) {
            System.out.println("Error fetching forecast: " + e.getMessage());
            return null;
        }
    }
}
