package com.data.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@ConditionalOnExpression(value = "${springdoc.api-docs.enabled:true}")
@Configuration
public class SwaggerConfig {
    private Info info() {
        Info info = new Info().title("Final Exam")
                .version("1.0.1")
                .description("Bài kiểm tra kết thúc môn");

        return info;
    }

    @Bean
    public OpenAPI openAPI() {
        OpenAPI openAPI = new OpenAPI()
                .info(info());
        return openAPI;
    }
}
