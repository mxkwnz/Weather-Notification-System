package org.example;

import java.util.List;

public class WeatherData {
    private String city;
    private String condition;
    private double temp;
    private double humidity;
    private double visibility;
    private double windSpeed;
    private List<Double> forecast;

    public void setCity(String city) {
        this.city = city;
    }
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public void setTemp(double temp) {
        this.temp = temp;
    }
    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }
    public void setVisibility(double visibility) {
        this.visibility = visibility;
    }
    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }
    public void setForecast(List<Double> forecast) {
        this.forecast = forecast;
    }
    @Override
    public String toString() {
        return city + " - " + condition + " (" + temp + "°C, Humidity - " + humidity + "% , \nVisibility - " + visibility + " km, Wind - " + windSpeed + " m/s)";
    }

    public String getCity() {
        return city;
    }
    public String getCondition() {
        return condition;
    }
    public double getTemp() {
        return temp;
    }
    public double getHumidity() {
        return humidity;
    }
    public double getVisibility() {
        return visibility;
    }
    public double getWindSpeed() {
        return windSpeed;
    }
    public List<Double> getForecast() {
        return forecast;
    }
}
