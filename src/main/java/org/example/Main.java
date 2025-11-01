package org.example;

import org.example.facade.WeatherSystemFacade;
import org.example.factory.StrategyFactory;
import org.example.observer.AppDisplay;
import org.example.observer.ForecastDisplay;
import org.example.observer.PhoneDisplay;
import org.example.observer.WeatherStation;
import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    private WeatherSystemFacade facade;

    public Main() {
        super("Weather Notification System");

        WeatherStation station = new WeatherStation();
        StrategyFactory factory = new StrategyFactory();
        facade = new WeatherSystemFacade(station, factory);

        PhoneDisplay phone = new PhoneDisplay();
        AppDisplay app = new AppDisplay();
        ForecastDisplay forecast = new ForecastDisplay();

        station.addObserver(phone);
        station.addObserver(app);
        station.addObserver(forecast);

        JTextField cityField = new JTextField(10);
        JComboBox<String> strategyBox = new JComboBox<>(new String[]{"Real-Time", "Manual", "Simulated"});
        JButton fetchBtn = new JButton("Fetch Weather");

        JPanel top = new JPanel();
        top.add(new JLabel("City:"));
        top.add(cityField);
        top.add(new JLabel("Strategy:"));
        top.add(strategyBox);
        top.add(fetchBtn);

        JPanel displays = new JPanel(new GridLayout(1, 3, 10, 10));
        displays.add(phone);
        displays.add(app);
        displays.add(forecast);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(displays, BorderLayout.CENTER);

        fetchBtn.addActionListener(e -> {
            String city = cityField.getText().trim();
            String strategy = (String) strategyBox.getSelectedItem();
            if (city.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter a city name!");
                return;
            }

            facade.updateWeather(city, strategy);
        });


        setSize(800, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
}
