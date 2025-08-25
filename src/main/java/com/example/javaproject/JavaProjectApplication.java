package com.example.javaproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The entry point for the Spring Boot application.  This class is located in
 * {@code com.example.javaproject} so that component scanning finds all
 * components in the same package or sub‑packages.  The package name matches
 * the directory structure under {@code src/main/java} (i.e.
 * {@code com/example/javaproject}) which is the conventional layout for
 * Java projects.
 */
@SpringBootApplication
public class JavaProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(JavaProjectApplication.class, args);
    }
}