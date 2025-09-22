package com.lcwd.test;

import org.junit.jupiter.api.*;

public class LifecycleDemoTest {
    @BeforeAll
    static void beforeAll() {
        System.out.println("==> Runs once before ALL tests");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("--> Runs before each test");
    }

    @Test
    void testOne() {
        System.out.println("Running testOne");
    }

    @Test
    void testTwo() {
        System.out.println("Running testTwo");
    }

    @AfterEach
    void afterEach() {
        System.out.println("--> Runs after each test");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("==> Runs once after ALL tests");
    }
}
