package org.example.climafit;

import javax.swing.*;

public class ClimaFitApp {

    public static void main(String[] args) {

        JFrame frame = new JFrame("ClimaFit - Desktop App");
        frame.setSize(420, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(null);

        JLabel cityLabel = new JLabel("Enter City:");
        cityLabel.setBounds(30, 30, 100, 25);

        JTextField cityField = new JTextField();
        cityField.setBounds(120, 30, 200, 25);

        JButton getOutfitBtn = new JButton("Get Outfit");
        getOutfitBtn.setBounds(60, 70, 120, 30);

        // 🔹 NEW BUTTON
        JButton saveBtn = new JButton("Save");
        saveBtn.setBounds(220, 70, 120, 30);

        JTextArea output = new JTextArea();
        output.setBounds(30, 120, 350, 200);
        output.setEditable(false);

        frame.add(cityLabel);
        frame.add(cityField);
        frame.add(getOutfitBtn);
        frame.add(saveBtn);
        frame.add(output);

        WeatherService weatherService = new WeatherService();
        OutfitService outfitService = new OutfitService();
        DatabaseManager dbManager = new DatabaseManager();   // 🔹 NEW


        final WeatherData[] lastWeather = new WeatherData[1];


        getOutfitBtn.addActionListener(e -> {

            String city = cityField.getText();

            if (city.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter a city name");
                return;
            }

            WeatherData weather = weatherService.getWeather(city);
            lastWeather[0] = weather;   // store for saving later

            String result = outfitService.recommend(weather);
            output.setText(result);
        });

        // 👉 Save button
        saveBtn.addActionListener(e -> {

            if (lastWeather[0] == null) {
                JOptionPane.showMessageDialog(frame,
                        "Please get outfit first before saving!");
                return;
            }

            String city = cityField.getText();
            String outfitText = output.getText();

            dbManager.saveHistory(city, lastWeather[0], outfitText);

            JOptionPane.showMessageDialog(frame,
                    " Data saved to database successfully!");
        });

        frame.setVisible(true);
    }
}
