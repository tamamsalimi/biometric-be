package id.co.barito.biometric.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class EmployeeResponse {
    private String code;
    private String name;
    private String email;
    private UUID id;
}
