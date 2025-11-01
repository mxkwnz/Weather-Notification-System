package org.example.builder;

import org.example.WeatherData;

import java.util.List;

public class WeatherDirector {
    public WeatherData construct(WeatherBuilder builder, String city, String condition, double temp, double humidity, double visibility, double windSpeed, List<Double> forecast) {
        builder.setCity(city);
        builder.setCondition(condition);
        builder.setTemp(temp);
        builder.setHumidity(humidity);
        builder.setVisibility(visibility);
        builder.setWindSpeed(windSpeed);
        builder.setForecast(forecast);
        return builder.build();
    }
}
