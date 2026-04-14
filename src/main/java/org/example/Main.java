package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point for the Mini Issue Tracker service.
 */
@SpringBootApplication
public class Main {

    /**
     * Boots the Spring application context.
     *
     * @param args command-line arguments passed at startup
     */
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}