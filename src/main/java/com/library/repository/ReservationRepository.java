package com.library.repository;

import com.library.model.Reservation;
import com.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUser(User user);

    List<Reservation> findByUserOrderByReservationDateDesc(User user);

    @Query("SELECT r FROM Reservation r WHERE r.status IN ('PENDING','ACTIVE') AND r.user = :user AND r.book.id = :bookId")
    List<Reservation> findActiveByUserAndBook(@Param("user") User user, @Param("bookId") Long bookId);

    List<Reservation> findByStatusIn(List<Reservation.Status> statuses);

    @Query("SELECT r FROM Reservation r WHERE r.status = 'ACTIVE' AND r.dueDate < :today")
    List<Reservation> findOverdueReservations(@Param("today") LocalDate today);

    long countByStatus(Reservation.Status status);
}
