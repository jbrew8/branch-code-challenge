package com.branchapp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;


@Configuration
public class RestConfig {

    @Bean
    public RestClient githubRestClient(
            @Value("${github.baseUrl}") final String baseUrl,
            RestClient.Builder builder
    ) {
        return builder.baseUrl(baseUrl).build();
    }

}
