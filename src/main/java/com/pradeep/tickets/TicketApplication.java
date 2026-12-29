package com.pradeep.tickets;

import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TicketApplication {
    public static void main(String[] args) {
        SpringApplication.run(TicketApplication.class, args);
    }

    // Adds sample events the first time the app runs
    @Bean
    CommandLineRunner seed(EventRepository events, BookingService service) {
        return args -> {
            if (events.count() > 0) return;
            service.createEvent("Tech Conference", "Hyderabad", LocalDate.now().plusMonths(1), 40);
            service.createEvent("Music Night", "Secunderabad", LocalDate.now().plusMonths(2), 30);
        };
    }
}
