package org.example.builder;

import org.example.WeatherData;

import java.util.List;

public interface WeatherBuilder {
    void setCity(String city);
    void setCondition(String condition);
    void setTemp(double temp);
    void setHumidity(double humidity);
    void setVisibility(double visibility);
    void setWindSpeed(double windSpeed);
    void setForecast(List<Double> forecast);
    WeatherData build();
}
