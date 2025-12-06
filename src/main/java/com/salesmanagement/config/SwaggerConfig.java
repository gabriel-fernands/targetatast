package com.salesmanagement.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi estoqueApi() {
        return GroupedOpenApi.builder()
                .group("Estoque")
                .packagesToScan("com.salesmanagement.estoque")
                .build();
    }

    @Bean
    public GroupedOpenApi commissionApi() {
        return GroupedOpenApi.builder()
                .group("Comissão")
                .packagesToScan("com.salesmanagement.commission")
                .build();
    }

    @Bean
    public GroupedOpenApi jurosApi() {
        return GroupedOpenApi.builder()
                .group("Juros")
                .packagesToScan("com.salesmanagement.juros")
                .build();
    }
}
