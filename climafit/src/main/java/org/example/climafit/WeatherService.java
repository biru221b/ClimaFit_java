package org.example.climafit;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

public class WeatherService {

    private static String apiKey;

    // Static block to load API key
    static {
        try (InputStream input = WeatherService.class.getClassLoader().getResourceAsStream("config.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                System.out.println("Sorry, unable to find config.properties");
            } else {
                prop.load(input);
                apiKey = prop.getProperty("weather.api.key");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public WeatherData getWeather(String city) {

        try {
            String apiUrl =
                    "https://api.weatherapi.com/v1/current.json?key="
                            + apiKey + "&q=" + city;

            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(con.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                response.append(line);
            }
            br.close();

            // Extract temperature (temp_c)
            String tempStr = response.substring(
                    response.indexOf("\"temp_c\":") + 9,
                    response.indexOf(",", response.indexOf("\"temp_c\":"))
            );
            double temperature = Double.parseDouble(tempStr);

            // Extract condition text
            String condition = response.substring(
                    response.indexOf("\"text\":\"") + 8,
                    response.indexOf("\"", response.indexOf("\"text\":\"") + 8)
            );

            return new WeatherData(temperature, condition);

        } catch (Exception e) {
            // It is often useful to print the error to understand why it failed
            e.printStackTrace();
            return new WeatherData(0, "Unavailable");
        }
    }
}