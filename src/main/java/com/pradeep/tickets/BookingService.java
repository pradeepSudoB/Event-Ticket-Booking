package com.pradeep.tickets;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {
    public record BookingResponse(Long bookingId, String customerName, List<Integer> seats) {}

    private final EventRepository events;
    private final SeatRepository seats;
    private final BookingRepository bookings;

    public BookingService(EventRepository events, SeatRepository seats, BookingRepository bookings) {
        this.events = events;
        this.seats = seats;
        this.bookings = bookings;
    }

    public List<Event> allEvents() { return events.findAll(); }

    public List<Seat> seatsOf(Long eventId) {
        if (!events.existsById(eventId)) throw new NoSuchElementException("Event not found");
        return seats.findByEventIdOrderBySeatNumber(eventId);
    }

    @Transactional
    public Event createEvent(String name, String venue, LocalDate date, int seatCount) {
        Event event = events.save(new Event(name, venue, date));
        seats.saveAll(IntStream.rangeClosed(1, seatCount).mapToObj(n -> new Seat(event, n)).toList());
        return event;
    }

    // All requested seats are booked, or none of them
    @Transactional
    public BookingResponse book(Long eventId, String name, String email, List<Long> seatIds) {
        List<Long> ids = seatIds.stream().distinct().toList();
        List<Seat> chosen = seats.lockSeats(eventId, ids);
        if (chosen.size() != ids.size()) throw new IllegalArgumentException("Invalid seat selection");
        Booking booking = bookings.save(new Booking(name, email));
        chosen.forEach(seat -> seat.book(booking));
        return new BookingResponse(booking.getId(), name,
                chosen.stream().map(Seat::getSeatNumber).toList());
    }

    @Transactional
    public void cancel(Long bookingId, String email) {
        Booking booking = bookings.findById(bookingId)
                .filter(b -> b.getEmail().equalsIgnoreCase(email))
                .orElseThrow(() -> new NoSuchElementException("Booking not found"));
        if (booking.isCancelled()) throw new IllegalStateException("Booking already cancelled");
        booking.cancel();
        seats.findByBookingId(bookingId).forEach(Seat::release);
    }
}
