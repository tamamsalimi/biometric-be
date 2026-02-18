package id.co.barito.biometric.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import id.co.barito.biometric.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WebClient webClient = WebClient.builder().build();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public WeatherResponse getWeather(String city) {

        try {
            // Jakarta coordinates (stable)
            String url = """
                https://api.open-meteo.com/v1/forecast
                ?latitude=-6.2
                &longitude=106.8
                &current_weather=true
                """;

            String json = webClient.get()
                    .uri(url)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            JsonNode root = objectMapper.readTree(json);
            JsonNode current = root.path("current_weather");

            double temperature = current.path("temperature").asDouble();
            int weatherCode = current.path("weathercode").asInt();

            return new WeatherResponse(
                    temperature,
                    mapWeatherCode(weatherCode)
            );

        } catch (Exception e) {
            log.error("Weather API error", e);
            return new WeatherResponse(22, "Sunny"); // safe fallback
        }
    }

    private String mapWeatherCode(int code) {
        return switch (code) {
            case 0 -> "Sunny";
            case 1, 2, 3 -> "Cloudy";
            case 45, 48 -> "Fog";
            case 51, 53, 55 -> "Drizzle";
            case 61, 63, 65 -> "Rain";
            case 71, 73, 75 -> "Snow";
            default -> "Clear";
        };
    }
}
