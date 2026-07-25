package sus_consult_api.project.client;

import sus_consult_api.project.dto.WikipediaResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WikipediaClient {
    private final RestClient restClient;

    public WikipediaClient(
            @Value("${wikipedia.url}") String baseUrl,
            RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public WikipediaResponseDTO searchDisease(String disease) {

        return restClient.get()
                .uri("/{disease}", disease)
                .header(
                        "User-Agent",
                        "SUS Educa API"
                )
                .retrieve()
                .body(WikipediaResponseDTO.class);

    }
}
