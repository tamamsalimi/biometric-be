package id.co.barito.biometric.repository;

import id.co.barito.biometric.entity.SpeechLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SpeechLogRepository extends JpaRepository<SpeechLog, UUID> {
}
