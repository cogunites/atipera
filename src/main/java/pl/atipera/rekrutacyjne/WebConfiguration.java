package pl.atipera.rekrutacyjne;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestClient;

@Configuration
public class WebConfiguration {

    @Bean
    @Profile("test")
    public RestClient restClient() {
        return RestClient.create("http://localhost:8089");
    }
}
