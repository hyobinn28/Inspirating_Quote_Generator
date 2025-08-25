package com.example.javaproject;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Basic context load test to verify that the Spring application context can
 * start without throwing any exceptions.  Keeping this test in the same
 * package as the main application class ensures that Spring Boot picks up
 * the correct configuration during component scanning.
 */
@SpringBootTest
class JavaProjectApplicationTests {

    @Test
    void contextLoads() {
        // If the application context fails to start, this test will fail.
    }
}