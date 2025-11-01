package org.example.strategy;

import org.example.WeatherData;
import org.example.builder.DefaultWeatherBuilder;
import org.example.builder.WeatherBuilder;
import org.example.builder.WeatherDirector;

import java.util.Arrays;
import java.util.List;

public class ManualStrategy implements UpdateStrategy {
    public WeatherData fetch(String city) {
        List<Double> forecast = Arrays.asList(20.5, 21.0, 19.5, 22.0, 23.0, 21.5, 20.0);
        WeatherBuilder builder = new DefaultWeatherBuilder();
        WeatherDirector director = new WeatherDirector();
        return director.construct(builder, city, "Rainy", 20.0,45.0,8.0,9.0, forecast);
    }
}
