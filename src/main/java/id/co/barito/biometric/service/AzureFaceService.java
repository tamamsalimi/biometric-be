package id.co.barito.biometric.service;

import com.fasterxml.jackson.databind.JsonNode;
import id.co.barito.biometric.config.AzureFaceConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class AzureFaceService {

    private final AzureFaceConfig faceConfig;
    private final WebClient webClient = WebClient.builder().build();

    // create person in Azure
    public String createPerson(String name) {

        String url = faceConfig.getEndpoint() +
                "/face/v1.0/persongroups/" +
                faceConfig.getPersonGroupId() + "/persons";

        JsonNode response = webClient.post()
                .uri(url)
                .header("Ocp-Apim-Subscription-Key", faceConfig.getKey())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"" + name + "\"}")
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        return response.get("personId").asText();
    }

    // add face to person
    public String addFace(String personId, byte[] imageBytes) {

        String url = faceConfig.getEndpoint()
                + "/face/v1.0/persongroups/"
                + faceConfig.getPersonGroupId()
                + "/persons/" + personId + "/persistedFaces";

        JsonNode response = webClient.post()
                .uri(url)
                .header("Ocp-Apim-Subscription-Key", faceConfig.getKey())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .bodyValue(imageBytes)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();

        return response.get("persistedFaceId").asText();
    }
}
