package org.example.builder;

import org.example.WeatherData;

import java.util.List;

public class DefaultWeatherBuilder implements WeatherBuilder {
    private WeatherData data = new WeatherData();

    public void setCity(String city) {
        data.setCity(city);
    }
    public void setCondition(String condition) {
        data.setCondition(condition);
    }
    public void setTemp(double temp) {
        data.setTemp(temp);
    }
    public void setHumidity(double humidity) {
        data.setHumidity(humidity);
    }
    public void setVisibility(double visibility) {
        data.setVisibility(visibility);
    }
    public void setWindSpeed(double windSpeed) {
        data.setWindSpeed(windSpeed);
    }
    public void setForecast(List<Double> forecast) {
        data.setForecast(forecast);
    }
    public WeatherData build(){
        return data;
    }
}
