package sus_consult_api.project.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class OpenApiConfig {
    @Value("${app.info.title}")
    private String title;

    @Value("${app.info.description}")
    private String description;

    @Value("${app.info.version}")
    private String version;

    @Value("${app.contact.name}")
    private String contactName;

    @Value("${app.contact.email}")
    private String contactEmail;

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title(title)
                                .version(version)
                                .description(description)
                                .contact(
                                        new Contact()
                                                .name(contactName)
                                                .email(contactEmail)
                                )
                );

    }
}
