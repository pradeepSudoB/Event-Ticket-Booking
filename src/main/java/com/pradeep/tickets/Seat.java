package com.pradeep.tickets;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Seat {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int seatNumber;
    @JsonIgnore
    @ManyToOne(optional = false)
    private Event event;
    @JsonIgnore
    @ManyToOne
    private Booking booking;

    protected Seat() {}
    public Seat(Event event, int seatNumber) { this.event = event; this.seatNumber = seatNumber; }

    public void book(Booking booking) {
        if (this.booking != null) throw new IllegalStateException("Seat " + seatNumber + " is already booked");
        this.booking = booking;
    }

    public void release() { booking = null; }

    public Long getId() { return id; }
    public int getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booking != null; }
}
