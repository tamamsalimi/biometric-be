package id.co.barito.biometric.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DatetimeResponse {
    private String day;
    private String date;
    private String time;
}
