package sus_consult_api.project.controller;

import sus_consult_api.project.dto.DiseaseResponseDTO;
import sus_consult_api.project.service.DiseaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diseases")
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Doenças",
        description = "Consulta informações sobre doenças utilizando uma API pública."
)
public class DiseaseController {
    private final DiseaseService diseaseService;

    @GetMapping("/{name}")
    @Operation(
            summary = "Consultar doença",
            description = "Retorna informações resumidas sobre uma doença."
    )
    public DiseaseResponseDTO searchDisease(
            @PathVariable
            @NotBlank(message = "O nome da doença deve ser informado.")
            String name) {

        return diseaseService.searchDisease(name);

    }
}
