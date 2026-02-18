package id.co.barito.biometric.controller;

import id.co.barito.biometric.dto.DatetimeResponse;
import id.co.barito.biometric.dto.WeatherResponse;
import id.co.barito.biometric.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/utils")
@RequiredArgsConstructor
public class UtilityController {

    private final WeatherService weatherService;

    @GetMapping("/datetime")
    public DatetimeResponse getDatetime() {

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Jakarta"));

        DateTimeFormatter dayFormatter =
                DateTimeFormatter.ofPattern("EEEE");

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy");

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("HH:mm");

        String day = now.format(dayFormatter);
        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);

        return new DatetimeResponse(day, date, time);
    }

    @GetMapping("/weather")
    public WeatherResponse getWeather(
            @RequestParam(defaultValue = "Jakarta") String city) {
        return weatherService.getWeather(city);
    }

}
