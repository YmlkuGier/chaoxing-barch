package com.ymlku.backend.controller;

import com.ymlku.backend.service.BaseTemplateService;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.nio.charset.StandardCharsets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class BaseTemplateControllerTests {

    @Test
    void returnsDefaultTemplateAsUtf8Text() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(
                new BaseTemplateController(new BaseTemplateService())).build();
        byte[] expectedContent;
        try (var inputStream = new ClassPathResource("config_template.ini").getInputStream()) {
            expectedContent = inputStream.readAllBytes();
        }

        mockMvc.perform(get("/api/base-templates/default"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("text/plain;charset=UTF-8"))
                .andExpect(content().encoding(StandardCharsets.UTF_8))
                .andExpect(content().bytes(expectedContent));
    }
}
