package com.ai.Resume.analyser.configuration;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class to load environment variables from .env file on application startup.
 * Uses dotenv-java library to read the .env file and set system properties.
 */
@Configuration
public class DotEnvConfiguration {

    static {
        try {
            // Load .env file from the project root or current working directory
            Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()  // Continue if .env file doesn't exist
                    .load();

            // Set environment variables as system properties for Spring to resolve
            // This allows @Value("${PROPERTY_NAME}") or System.getenv() to access them
            dotenv.entries().forEach(entry -> {
                // Skip if already set via environment
                if (System.getenv(entry.getKey()) == null) {
                    System.setProperty(entry.getKey(), entry.getValue());
                }
            });

        } catch (Exception e) {
            // Log but don't fail startup if .env loading fails
            System.out.println("Warning: Failed to load .env file: " + e.getMessage());
        }
    }
}
