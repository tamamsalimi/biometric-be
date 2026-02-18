package id.co.barito.biometric.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "speech_logs")
@Getter
@Setter
public class SpeechLog {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID employeeId;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String transcript;

    private Double confidence;
    private LocalDateTime createdAt;
}
