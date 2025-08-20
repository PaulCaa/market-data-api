package ar.com.pablocaamano.market_data_api.client.configuration;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "provider.byma")
public class BymaDataConfiguration {
    public static final String BYMA_DATA_REST_TEMPLATE = "bymaDataRestTemplate";

    private String baseUrl;
    private String cedearUrn;
    private String etfUrn;
    private String marketOpenUrn;
    @Value("${rest-template.timeout}")
    private int timeout;

    @Bean(BYMA_DATA_REST_TEMPLATE)
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder
                .readTimeout(Duration.ofMillis(timeout))
                .build();
    }
}
