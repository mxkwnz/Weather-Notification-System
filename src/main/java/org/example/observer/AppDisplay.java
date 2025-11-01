package org.example.observer;

import org.example.WeatherData;

import javax.swing.*;

public class AppDisplay extends JPanel implements WeatherObserver {
    private JTextArea area = new JTextArea(3, 20);

    public AppDisplay() {
        setBorder(BorderFactory.createTitledBorder("App Display"));
        area.setEditable(false);
        add(new JScrollPane(area));
    }

    public void update(WeatherData data) {
        area.setText(data.toString());
    }
}
