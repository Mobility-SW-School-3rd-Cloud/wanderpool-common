package com.wanderpool.be.global.config;

import static org.assertj.core.api.Assertions.assertThat;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

class SwaggerConfigTest {

    @Test
    void openApiUsesConfiguredInfo() {
        // given
        SwaggerConfig config = new SwaggerConfig("Member API", "Member service API");

        // when
        OpenAPI openAPI = config.openAPI();

        // then
        assertThat(openAPI.getInfo().getTitle()).isEqualTo("Member API");
        assertThat(openAPI.getInfo().getDescription()).isEqualTo("Member service API");
    }
}
