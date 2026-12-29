package com.pradeep.tickets;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class BookingServiceTest {
    @Autowired BookingService service;

    @Test
    void sameSeatCannotBeBookedTwice() {
        Event event = service.createEvent("Test", "Hall", LocalDate.now().plusDays(1), 2);
        List<Long> seat = List.of(service.seatsOf(event.getId()).get(0).getId());

        service.book(event.getId(), "A", "a@test.com", seat);

        assertThrows(IllegalStateException.class,
                () -> service.book(event.getId(), "B", "b@test.com", seat));
    }
}