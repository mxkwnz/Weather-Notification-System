package org.example.observer;

import org.example.WeatherData;

import javax.swing.*;
import java.util.List;

public class ForecastDisplay extends JPanel implements WeatherObserver {
    private JTextArea area = new JTextArea(7, 15);
    private static final String[] WEEKDAYS =
            {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

    public ForecastDisplay() {
        setBorder(BorderFactory.createTitledBorder("Forecast Display"));
        area.setEditable(false);
        add(new JScrollPane(area));
    }

    public void update(WeatherData data) {
        StringBuilder sb = new StringBuilder();
        List<Double> forecast = data.getForecast();
        for (int i = 0; i < forecast.size(); i++) {
            sb.append(WEEKDAYS[i]).append(": ").append(String.format("%.1f°C", forecast.get(i))).append("\n");
        }
        area.setText(sb.toString());
    }
}