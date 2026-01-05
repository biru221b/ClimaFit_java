package org.example.climafit;

public class OutfitService {

    public String recommend(WeatherData data) {

        StringBuilder sb = new StringBuilder();

        sb.append("Temperature: ").append(data.temperature).append(" °C\n");
        sb.append("Condition: ").append(data.condition).append("\n\n");
        sb.append("Recommended Outfit:\n");

        if (data.temperature < 10) {
            sb.append("- Heavy Jacket\n- Woolen Sweater\n- Gloves");
        } else if (data.temperature < 20) {
            sb.append("- Light Jacket\n- Full Sleeve Shirt");
        } else if (data.temperature < 30) {
            sb.append("- T-Shirt\n- Light Pants");
        } else {
            sb.append("- Cotton Clothes\n- Stay Hydrated");
        }

        return sb.toString();
    }
}
