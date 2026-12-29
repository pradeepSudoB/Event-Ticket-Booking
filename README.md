# Event Ticket Booking
Java 17, Spring Boot, Spring Data JPA, MySQL, REST API, HTML/CSS/JavaScript.

## Features
- Event list and seat grid
- Book up to 6 seats at once, all or nothing
- Row locking to prevent double booking
- Cancel a booking, which frees its seats
- Input validation and error handling

## Run
Set DB_PASSWORD (and DB_USER if not root), then `mvn spring-boot:run`.
Open http://localhost:8080. Tests: `mvn test`.

## API
| Method | Path |
|---|---|
| GET, POST | /api/events |
| GET | /api/events/{id}/seats |
| POST | /api/events/{id}/bookings |
| DELETE | /api/bookings/{id}?email= |

## Limitations
No login or payments. Anyone can create events.
