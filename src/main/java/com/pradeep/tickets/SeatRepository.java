package com.pradeep.tickets;

import jakarta.persistence.LockModeType;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByEventIdOrderBySeatNumber(Long eventId);

    List<Seat> findByBookingId(Long bookingId);

    // Row locks make a second request wait; id order avoids deadlocks
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Seat s where s.event.id = :eventId and s.id in :ids order by s.id")
    List<Seat> lockSeats(@Param("eventId") Long eventId, @Param("ids") List<Long> ids);
}
