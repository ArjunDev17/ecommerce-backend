package com.logiCoy.ecommerce.integration;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.MySQLContainer;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Integration test using Testcontainers for MySQL.
 * Spins up a real MySQL instance and loads Spring context.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductControllerIT {

    // Testcontainers MySQL instance
    static MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Autowired
    private TestRestTemplate restTemplate;

    @BeforeAll
    static void startContainer() {
        mysql.start();

        // Inject MySQL container properties into Spring before context loads
        System.setProperty("spring.datasource.url", mysql.getJdbcUrl());
        System.setProperty("spring.datasource.username", mysql.getUsername());
        System.setProperty("spring.datasource.password", mysql.getPassword());

        // Disable Flyway for test or use test-specific migration file
        System.setProperty("spring.flyway.enabled", "false");
    }

    @AfterAll
    static void stopContainer() {
        mysql.stop();
    }

    @Test
    @Order(1)
    void contextLoads() {
        Assertions.assertTrue(mysql.isRunning(), "MySQL Testcontainer should be running");
    }

    @Test
    @Order(2)
    void testGetProducts() {
        // Test actual endpoint: /api/products
        var resp = restTemplate.getForEntity("/api/products", String.class);

        Assertions.assertEquals(200, resp.getStatusCodeValue());
    }
}
