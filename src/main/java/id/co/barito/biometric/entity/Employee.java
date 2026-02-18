package id.co.barito.biometric.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "employee_code", unique = true)
    private String employeeCode;

    private String fullName;
    private String email;

    private LocalDateTime createdAt;
}
