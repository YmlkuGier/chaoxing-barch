package com.ymlku.backend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class BackendApplicationTests {

    @TempDir
    static Path configDirectory;

    @DynamicPropertySource
    static void configureDirectories(DynamicPropertyRegistry registry) {
        registry.add("app.config-dir", configDirectory::toString);
    }

    @Test
    void contextLoads() {
        assertTrue(Files.isDirectory(configDirectory.resolve("base-templates")));
        assertTrue(Files.isDirectory(configDirectory.resolve("configurations")));
        assertTrue(Files.isDirectory(configDirectory.resolve("containers")));
    }

}
