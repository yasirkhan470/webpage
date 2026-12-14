package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppTest {

    @Test
    public void testGreeting() {
        App app = new App();
        assertEquals("Hello from Jenkins CI/CD Pipeline!", app.getGreeting());
    }

    @Test
    public void testAdd() {
        App app = new App();
        assertEquals(10, app.add(4, 6));
    }
}
