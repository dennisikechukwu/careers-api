package winich_careers_api.com.winichfarms.careers.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ResendConfig {

    @Value("${resend.api-key}")
    private String apiKey;

    // Single RestClient bean pre-configured with Resend base URL and auth header
    @Bean
    public RestClient resendClient() {
        return RestClient.builder()
                .baseUrl("https://api.resend.com")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}
