package com.hemmerich.applicationTracker.controller;

import com.hemmerich.applicationTracker.model.Application;
import com.hemmerich.applicationTracker.model.Event;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApplicationTrackerTest {

    @Test
    void testAddAndGetApplication() {
        ApplicationTracker tracker = new ApplicationTracker();
        Application app = new Application("Netflix", "Senior Eng");
        tracker.addApplication(app);
        
        assertEquals(1, tracker.getCount());
        assertEquals(app, tracker.getApplication(app.getId()));
    }

    @Test
    void testUpdateApplication() {
        ApplicationTracker tracker = new ApplicationTracker();
        Application app = new Application("Hulu", "Dev");
        tracker.addApplication(app);
        
        app.setStatus("Interviewing");
        tracker.updateApplication(app);
        
        Application retrieved = tracker.getApplication(app.getId());
        assertEquals("Interviewing", retrieved.getStatus());
    }

    @Test
    void testInsertionSort() throws InterruptedException {
        ApplicationTracker tracker = new ApplicationTracker();
        
        Application app1 = new Application("App1", "Role"); // Oldest
        Thread.sleep(10);
        Application app2 = new Application("App2", "Role"); // Middle
        Thread.sleep(10);
        Application app3 = new Application("App3", "Role"); // Newest
        
        // Add in random order
        tracker.addApplication(app2);
        tracker.addApplication(app3);
        tracker.addApplication(app1);
        
        // Sort (Expected: App3, App2, App1 because Descending Order)
        List<Application> sorted = tracker.getSortedApplications();
        
        assertEquals(3, sorted.size());
        assertEquals(app3, sorted.get(0), "Most recent should be first");
        assertEquals(app2, sorted.get(1));
        assertEquals(app1, sorted.get(2), "Oldest should be last");
    }

    @Test
    void testInsertionSortUpdates() throws InterruptedException {
        ApplicationTracker tracker = new ApplicationTracker();
        
        Application app1 = new Application("App1", "Role");
        Application app2 = new Application("App2", "Role");
        
        tracker.addApplication(app1);
        tracker.addApplication(app2);
        
        Thread.sleep(10);
        app1.addEvent(new Event("New Update"));
        
        List<Application> sorted = tracker.getSortedApplications();
        
        assertEquals(app1, sorted.get(0), "App1 should be first after update");
        assertEquals(app2, sorted.get(1));
    }
}
