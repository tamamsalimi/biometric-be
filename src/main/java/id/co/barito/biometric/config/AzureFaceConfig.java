package id.co.barito.biometric.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class AzureFaceConfig {

    // Azure Face API key
    @Value("${azure.face.key}")
    private String key;

    // Azure endpoint
    @Value("${azure.face.endpoint}")
    private String endpoint;

    // Person group id for face recognition
    @Value("${azure.face.personGroupId}")
    private String personGroupId;
}
