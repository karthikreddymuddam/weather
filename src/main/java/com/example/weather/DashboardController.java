package com.example.weather;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {
    
    @Autowired
    private WeatherService weatherService;
    
    @GetMapping
    public String showDashboard(@RequestParam(defaultValue = "London") String city,
                               @RequestParam(defaultValue = "GB") String country,
                               Model model) {
        WeatherResponse weather = weatherService.getWeatherByCity(city, country);
        WeatherData forecast = weatherService.getWeatherForecast(city, country);
        
        model.addAttribute("weather", weather);
        model.addAttribute("forecast", forecast);
        model.addAttribute("city", city);
        model.addAttribute("country", country);
        
        return "dashboard";
    }
    
    @PostMapping("/search")
    public String searchWeather(@RequestParam String city,
                               @RequestParam String country,
                               Model model) {
        return "redirect:/dashboard?city=" + city + "&country=" + country;
    }
}
