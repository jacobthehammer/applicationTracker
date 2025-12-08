package com.hemmerich.applicationTracker.view;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GUITest {
    @Test
    void testMainClassExists() {
        try {
            Class.forName("com.hemmerich.applicationTracker.view.MainApplication");
        } catch (ClassNotFoundException e) {
            fail("MainApplication class should exist");
        }
    }
}
