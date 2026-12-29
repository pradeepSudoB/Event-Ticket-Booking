package com.pradeep.tickets;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BookingController {
    public record EventRequest(@NotBlank String name, @NotBlank String venue,
                               @NotNull @Future LocalDate eventDate, @Min(1) @Max(200) int seatCount) {}
    public record BookingRequest(@NotBlank String name, @NotBlank @Email String email,
                                 @NotEmpty @Size(max = 6) List<@NotNull Long> seatIds) {}

    private final BookingService service;

    public BookingController(BookingService service) { this.service = service; }

    @GetMapping("/events")
    public List<Event> events() { return service.allEvents(); }

    @PostMapping("/events")
    @ResponseStatus(HttpStatus.CREATED)
    public Event create(@Valid @RequestBody EventRequest r) {
        return service.createEvent(r.name(), r.venue(), r.eventDate(), r.seatCount());
    }

    @GetMapping("/events/{id}/seats")
    public List<Seat> seats(@PathVariable Long id) { return service.seatsOf(id); }

    @PostMapping("/events/{id}/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingService.BookingResponse book(@PathVariable Long id, @Valid @RequestBody BookingRequest r) {
        return service.book(id, r.name(), r.email(), r.seatIds());
    }

    @DeleteMapping("/bookings/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancel(@PathVariable Long id, @RequestParam String email) { service.cancel(id, email); }
}
