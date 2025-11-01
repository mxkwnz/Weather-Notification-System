package org.example.strategy;

import org.example.WeatherData;
import org.example.builder.DefaultWeatherBuilder;
import org.example.builder.WeatherBuilder;
import org.example.builder.WeatherDirector;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RealTimeStrategy implements UpdateStrategy {
    private final Random rand = new Random();

    @Override
    public WeatherData fetch(String city) {
        double temperature = Math.round(15 + rand.nextDouble() * 20);
        double humidity = Math.round(30 + rand.nextDouble() * 60);
        double visibility = Math.round(5 + rand.nextDouble() * 10);
        double windSpeed = Math.round(5 + rand.nextDouble() * 15);

        String condition;
        if (temperature >= 30) condition = "Sunny";
        else if (visibility < 15) condition = "Cloudy";
        else if (humidity > 70) condition = "Rainy";
        else if (windSpeed > 15) condition = "Windy";
        else condition = "Partly Cloudy";

        List<Double> forecast = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            forecast.add(temperature + rand.nextDouble() * 3 - 1.5);
        }

        WeatherBuilder builder = new DefaultWeatherBuilder();
        WeatherDirector director = new WeatherDirector();
        return director.construct(builder, city, condition, temperature, humidity, visibility, windSpeed, forecast);
    }
}
