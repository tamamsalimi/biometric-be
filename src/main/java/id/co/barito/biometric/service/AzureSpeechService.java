package id.co.barito.biometric.service;

import com.microsoft.cognitiveservices.speech.*;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.audio.AudioInputStream;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import id.co.barito.biometric.config.AzureSpeechConfig;
import id.co.barito.biometric.entity.SpeechLog;
import id.co.barito.biometric.repository.SpeechLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AzureSpeechService {

    private final AzureSpeechConfig speechConfig;
    private final SpeechLogRepository speechRepo;

    public String speechToText(byte[] audioBytes, UUID employeeId) throws Exception {

        SpeechConfig config = SpeechConfig.fromSubscription(
                speechConfig.getKey(),
                speechConfig.getRegion()
        );
        config.setSpeechRecognitionLanguage(speechConfig.getLanguage());

        // ⭐ save temp wav file
        File tempFile = File.createTempFile("speech-", ".wav");
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            fos.write(audioBytes);
        }

        // ⭐ let Azure read wav file directly
        AudioConfig audioConfig = AudioConfig.fromWavFileInput(tempFile.getAbsolutePath());

        SpeechRecognizer recognizer = new SpeechRecognizer(config, audioConfig);
        SpeechRecognitionResult result = recognizer.recognizeOnceAsync().get();

        String transcript = result.getText();

        tempFile.delete(); // cleanup

        // save DB
        SpeechLog log = new SpeechLog();
        log.setEmployeeId(employeeId);
        log.setTranscript(transcript);
        log.setConfidence(0.95);
        log.setCreatedAt(LocalDateTime.now());
        speechRepo.save(log);

        return transcript;
    }
}
