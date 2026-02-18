package id.co.barito.biometric.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class AzureSpeechConfig {

    @Value("${azure.speech.key}")
    private String key;

    @Value("${azure.speech.region}")
    private String region;

    @Value("${azure.speech.language:en-US}")
    private String language;
}
