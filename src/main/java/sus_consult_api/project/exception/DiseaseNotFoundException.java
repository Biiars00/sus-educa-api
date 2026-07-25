package sus_consult_api.project.exception;

public class DiseaseNotFoundException extends RuntimeException {
    public DiseaseNotFoundException(String disease) {
        super("Não foi possível localizar informações para a doença: " + disease);
    }
}
