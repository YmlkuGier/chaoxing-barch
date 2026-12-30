package com.ymlku.backend.config;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DirectoryInitializationConfigTests {

    @TempDir
    Path temporaryDirectory;

    @Test
    void createsDirectoriesUnderConfiguredLocation() throws IOException {
        Path configDirectory = temporaryDirectory.resolve("nested/config");

        new DirectoryInitializationConfig(configDirectory.toString()).initialize();

        assertTrue(Files.isDirectory(configDirectory.resolve("base-templates")));
        assertTrue(Files.isDirectory(configDirectory.resolve("configurations")));
        assertTrue(Files.isDirectory(configDirectory.resolve("containers")));
    }

    @Test
    void preservesExistingFilesOnRepeatedInitialization() throws IOException {
        DirectoryInitializationConfig initializationConfig =
                new DirectoryInitializationConfig(temporaryDirectory.toString());
        initializationConfig.initialize();
        Path existingFile = temporaryDirectory.resolve("base-templates/template.ini");
        Files.writeString(existingFile, "existing content");

        initializationConfig.initialize();

        assertEquals("existing content", Files.readString(existingFile));
    }

    @Test
    void failsWhenDirectoryPathIsAnExistingFile() throws IOException {
        Files.writeString(temporaryDirectory.resolve("base-templates"), "existing content");
        DirectoryInitializationConfig initializationConfig =
                new DirectoryInitializationConfig(temporaryDirectory.toString());

        assertThrows(IOException.class, initializationConfig::initialize);
    }
}
