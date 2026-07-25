package sus_consult_api.project.service;

import sus_consult_api.project.client.WikipediaClient;
import sus_consult_api.project.dto.DiseaseResponseDTO;
import sus_consult_api.project.dto.WikipediaResponseDTO;
import sus_consult_api.project.exception.DiseaseNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DiseaseService {
    private final WikipediaClient wikipediaClient;

    public DiseaseResponseDTO searchDisease(String disease) {

        WikipediaResponseDTO response =
                wikipediaClient.searchDisease(disease);

        if (response == null ||
                response.getExtract() == null ||
                response.getExtract().isBlank()) {

            throw new DiseaseNotFoundException(disease);

        }

        String source = null;

        if (response.getContentUrls() != null
                && response.getContentUrls().getDesktop() != null) {

            source = response.getContentUrls()
                    .getDesktop()
                    .getPage();

        }

        return DiseaseResponseDTO.builder()
                .disease(response.getTitle())
                .description(response.getExtract())
                .source(source)
                .build();

    }
}
