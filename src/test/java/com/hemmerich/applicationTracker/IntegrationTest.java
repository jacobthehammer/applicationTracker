package com.hemmerich.applicationTracker;

import com.hemmerich.applicationTracker.controller.ApplicationTracker;
import com.hemmerich.applicationTracker.model.Application;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class IntegrationTest {

    @Test
    void testEndToEndFlow() throws InterruptedException {
        // Simulate App Start
        ApplicationTracker tracker = new ApplicationTracker();
        assertEquals(0, tracker.getCount());

        // Simulate "Add Application"
        Application app1 = new Application("Google", "SWE");
        tracker.addApplication(app1);
        
        Thread.sleep(20); // Ensure time difference for sort
        
        Application app2 = new Application("Apple", "iOS Dev");
        tracker.addApplication(app2);

        assertEquals(2, tracker.getCount());

        // Simulate "Sort" click (Fetch Sorted List)
        // Default Sort: Manual Insertion Sort by LastUpdated (Descending - Newest First)
        // app2 is newer than app1
        List<Application> sorted = tracker.getSortedApplications();
        assertEquals(2, sorted.size());
        
        assertEquals(app2.getId(), sorted.get(0).getId(), "Newest app should be first");
        assertEquals(app1.getId(), sorted.get(1).getId());
        
        // Simulate "Edit" - updating status of the older app (app1)
        app1.setStatus("Phone Screen");
        tracker.updateApplication(app1); // Controller update
        
        // Now app1 should be newer (updated just now) vs app2 (created 20ms+ ago)
        List<Application> resorted = tracker.getSortedApplications();
        
        assertEquals(app1.getId(), resorted.get(0).getId(), "Updated app should now be first");
        assertEquals(app2.getId(), resorted.get(1).getId());
    }
}
