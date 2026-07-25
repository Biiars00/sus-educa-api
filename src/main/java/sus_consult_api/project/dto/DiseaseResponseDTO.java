package sus_consult_api.project.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DiseaseResponseDTO {
    private String disease;

    private String description;

    private String source;
}
