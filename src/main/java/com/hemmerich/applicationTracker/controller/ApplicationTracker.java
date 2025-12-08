package com.hemmerich.applicationTracker.controller;

import com.hemmerich.applicationTracker.model.Application;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Controller class to manage Job Applications.
 * Uses a HashMap for storage and implements Insertion Sort for retrieval.
 */
public class ApplicationTracker {
    private Map<UUID, Application> applicationMap;

    public ApplicationTracker() {
        this.applicationMap = new HashMap<>();
    }

    /**
     * Adds a new application to the tracker.
     */
    public void addApplication(Application app) {
        if (app != null) {
            applicationMap.put(app.getId(), app);
        }
    }

    /**
     * Retrieves an application by ID.
     */
    public Application getApplication(UUID id) {
        return applicationMap.get(id);
    }

    /**
     * Updates an existing application. 
     */
    public void updateApplication(Application app) {
        if (app != null && applicationMap.containsKey(app.getId())) {
            applicationMap.put(app.getId(), app);
        }
    }

    /**
     * Deletes an application by ID.
     */
    public void deleteApplication(UUID id) {
        applicationMap.remove(id);
    }

    /**
     * Returns a list of applications sorted by Date Last Updated.
     * Implements MANUAL INSERTION SORT.
     * @return Sorted List of Application
     */
    public List<Application> getSortedApplications() {
        List<Application> applications = new ArrayList<>(applicationMap.values());
        insertionSort(applications);
        return applications;
    }

    /**
     * Manual implementation of Insertion Sort.
     * Sorts in-place.
     * Criteria: Date Last Updated (Descending - Newest first)
     */
    private void insertionSort(List<Application> list) {
        int n = list.size();
        for (int i = 1; i < n; ++i) {
            Application key = list.get(i);
            int j = i - 1;

            /* Move elements of list[0..i-1], that are 
               OLDER than key (since we want Newest/Largest first), 
               to one position ahead of their current position */
            
            while (j >= 0 && list.get(j).getLastUpdated().compareTo(key.getLastUpdated()) < 0) {
                list.set(j + 1, list.get(j));
                j = j - 1;
            }
            list.set(j + 1, key);
        }
    }
    
    public int getCount() {
        return applicationMap.size();
    }
}
