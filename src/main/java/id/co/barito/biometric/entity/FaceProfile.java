package id.co.barito.biometric.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "face_profiles")
@Getter
@Setter
public class FaceProfile {

    @Id
    @GeneratedValue
    private UUID id;

    private UUID employeeId;
    private String azurePersonId;
    private String faceImageUrl;
    private LocalDateTime createdAt;
}
