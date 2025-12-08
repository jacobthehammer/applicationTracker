package com.hemmerich.applicationTracker.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationTest {

    @Test
    void testApplicationCreation() {
        Application app = new Application("Google", "Software Engineer");
        assertNotNull(app.getId());
        assertEquals("Google", app.getCompanyName());
        assertEquals("Software Engineer", app.getJobTitle());
        assertEquals("Applied", app.getStatus());
        assertEquals(1, app.getHistory().size(), "Should have initial creation event");
    }

    @Test
    void testAddEventUpdatesLastUpdated() throws InterruptedException {
        Application app = new Application("Amazon", "Developer");
        var initialUpdate = app.getLastUpdated();
        
        Thread.sleep(10);
        
        app.addEvent(new Event("Phone Screen Scheduled"));
        
        assertTrue(app.getLastUpdated().isAfter(initialUpdate), "LastUpdated should be updated after adding event");
        assertEquals(2, app.getHistory().size());
        assertEquals("Phone Screen Scheduled", app.getHistory().getLast().getDescription());
    }

    @Test
    void testSetStatus() {
        Application app = new Application("Meta", "Engineer");
        app.setStatus("Rejected");
        
        assertEquals("Rejected", app.getStatus());
        assertEquals(2, app.getHistory().size());
        assertTrue(app.getHistory().getLast().getDescription().contains("Rejected"));
    }
}
