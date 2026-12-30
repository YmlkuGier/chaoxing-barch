package com.ymlku.backend.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class DirectoryInitializationConfig {

    private final Path configDirectory;

    public DirectoryInitializationConfig(@Value("${app.config-dir}") String configDirectory) {
        this.configDirectory = Path.of(configDirectory);
    }

    @PostConstruct
    public void initialize() throws IOException {
        Files.createDirectories(configDirectory.resolve("base-templates"));
        Files.createDirectories(configDirectory.resolve("configurations"));
        Files.createDirectories(configDirectory.resolve("containers"));
    }
}
