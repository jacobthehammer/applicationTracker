package com.hemmerich.applicationTracker.model;

import java.time.LocalDateTime;

/**
 * Represents an event in the history of a job application.
 * Corresponds to a node in the Linked List history.
 */
public class Event {
    private LocalDateTime eventDate;
    private String description;

    public Event(String description) {
        this.eventDate = LocalDateTime.now();
        this.description = description;
    }

    public Event(LocalDateTime eventDate, String description) {
        this.eventDate = eventDate;
        this.description = description;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Event{" +
                "date=" + eventDate +
                ", description='" + description + '\'' +
                '}';
    }
}
