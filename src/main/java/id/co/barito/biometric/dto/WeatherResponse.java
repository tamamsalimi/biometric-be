package id.co.barito.biometric.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class WeatherResponse {
    private double temperature;
    private String weather;
}
