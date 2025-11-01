package org.example.observer;


import org.example.WeatherData;

import javax.swing.*;

public class PhoneDisplay extends JPanel implements WeatherObserver {
    private JTextArea label = new JTextArea("Waiting...");

    public PhoneDisplay() {
        setBorder(BorderFactory.createTitledBorder("Phone Display"));
        add(label);
    }

    public void update(WeatherData data) {
        label.setText(data.getCity() + ":" + data.getCondition() +
                "\n Temperature:" + Math.round(data.getTemp() * 10.0) / 10.0 + " °C, \n Humidity:" + Math.round(data.getHumidity() * 10.0) / 10.0 +
                " %, \n Visibility:" + Math.round(data.getVisibility() * 10.0) / 10.0 + " km, \n Wind Speed:" + Math.round(data.getWindSpeed() * 10.0) / 10.0 + " m/sec");
    }
}

