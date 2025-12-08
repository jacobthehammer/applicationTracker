package com.hemmerich.applicationTracker.model;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.UUID;

/**
 * Represents a Job Application.
 * Contains core details and a history of events (Linked List).
 */
public class Application {
    private UUID id;
    private String companyName;
    private String jobTitle;
    private String status;
    private LinkedList<Event> history;
    private LocalDateTime dateApplied;
    private LocalDateTime lastUpdated;

    public Application(String companyName, String jobTitle) {
        this.id = UUID.randomUUID();
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.status = "Applied";
        this.history = new LinkedList<>();
        this.dateApplied = LocalDateTime.now();
        this.lastUpdated = this.dateApplied;
        
        // Initial event
        addEvent(new Event(this.dateApplied, "Application created and submitted."));
    }

    public void addEvent(Event event) {
        this.history.add(event);
        this.lastUpdated = event.getEventDate();
    }

    public void setStatus(String status) {
        this.status = status;
        addEvent(new Event("Status changed to: " + status));
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public UUID getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getJobTitle() { return jobTitle; }
    public String getStatus() { return status; }
    public LinkedList<Event> getHistory() { return history; }
    public LocalDateTime getDateApplied() { return dateApplied; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }

    @Override
    public String toString() {
        return companyName + " - " + jobTitle + " (" + status + ")";
    }
}
