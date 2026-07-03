package winich_careers_api.com.winichfarms.careers.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    // Configures the metadata shown at the top of the Swagger UI page
    @Bean
    public OpenAPI winichCareersOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Winich Farms Careers API")
                        .description("REST API for the Winich Farms job board and application submission flow")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Winich Farms")
                                .email("careers@winichfarms.com")));
    }
}
