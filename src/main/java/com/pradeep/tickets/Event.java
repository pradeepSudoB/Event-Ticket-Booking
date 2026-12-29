package com.pradeep.tickets;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String venue;
    private LocalDate eventDate;

    protected Event() {}
    public Event(String name, String venue, LocalDate eventDate) {
        this.name = name; this.venue = venue; this.eventDate = eventDate;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getVenue() { return venue; }
    public LocalDate getEventDate() { return eventDate; }
}
