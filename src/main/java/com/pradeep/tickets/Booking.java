package com.pradeep.tickets;

import jakarta.persistence.*;

@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private String email;
    private boolean cancelled;

    protected Booking() {}
    public Booking(String customerName, String email) {
        this.customerName = customerName; this.email = email;
    }

    public void cancel() { cancelled = true; }

    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getEmail() { return email; }
    public boolean isCancelled() { return cancelled; }
}
