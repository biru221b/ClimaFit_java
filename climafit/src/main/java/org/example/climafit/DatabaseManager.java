package org.example.climafit;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Properties;

public class DatabaseManager {

    private static String url;
    private static String user;
    private static String password;

    // Static block to load credentials when the class is first used
    static {
        try (InputStream input = DatabaseManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
            } else {
                prop.load(input);
                url = prop.getProperty("db.url");
                user = prop.getProperty("db.user");
                password = prop.getProperty("db.password");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void saveHistory(String city,
                            WeatherData data,
                            String outfit) {

        String sql = "INSERT INTO weather_history " +
                "(city, temperature, condition_text, outfit) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, city);
            ps.setDouble(2, data.temperature);
            ps.setString(3, data.condition);
            ps.setString(4, outfit);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}