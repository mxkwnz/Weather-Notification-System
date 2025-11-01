package org.example.strategy;

import org.example.WeatherData;
import org.example.builder.DefaultWeatherBuilder;
import org.example.builder.WeatherBuilder;
import org.example.builder.WeatherDirector;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimulatedStrategy implements UpdateStrategy {
    private Random rand = new Random();
    public WeatherData fetch(String city){
        String[] conditions = {"Sunny", "Cloudy", "Rainy", "Windy"};
        String cond = conditions[rand.nextInt(conditions.length)];
        double temp = Math.round(rand.nextDouble() * 30);
        double humidity = Math.round(40 + rand.nextDouble() * 50);
        double visibility = Math.round(5 + rand.nextDouble()*10);
        double windSpeed = Math.round(rand.nextDouble()*15);

        List<Double> forecast = new ArrayList<>();
        for (int i = 0; i<7; i++)
            forecast.add(temp + rand.nextDouble()*4-2);

        WeatherBuilder builder = new DefaultWeatherBuilder();
        WeatherDirector director = new WeatherDirector();
        return director.construct(builder, city, cond, temp, humidity, visibility, windSpeed, forecast);
    }
}
