package com.library.service;

import com.library.dto.ReservationDTO;
import com.library.model.Book;
import com.library.model.Reservation;
import com.library.model.User;
import com.library.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BookService bookService;
    private final UserService userService;

    public ReservationService(ReservationRepository reservationRepository,
                               BookService bookService,
                               UserService userService) {
        this.reservationRepository = reservationRepository;
        this.bookService = bookService;
        this.userService = userService;
    }

    @Transactional
    public ReservationDTO createReservation(Long bookId, String username) {
        User user = userService.findByUsername(username);
        Book book = bookService.findById(bookId);

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("No copies available for this book");
        }

        List<Reservation> existing = reservationRepository.findActiveByUserAndBook(user, bookId);
        if (!existing.isEmpty()) {
            throw new RuntimeException("You already have an active reservation for this book");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookService.save(book);

        Reservation reservation = Reservation.builder()
                .user(user)
                .book(book)
                .reservationDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .status(Reservation.Status.ACTIVE)
                .build();

        return toDTO(reservationRepository.save(reservation));
    }

    public List<ReservationDTO> getUserReservations(String username) {
        User user = userService.findByUsername(username);
        return reservationRepository.findByUserOrderByReservationDateDesc(user)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public ReservationDTO returnBook(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (reservation.getStatus() != Reservation.Status.ACTIVE) {
            throw new RuntimeException("Reservation is not active");
        }

        reservation.setStatus(Reservation.Status.RETURNED);
        reservation.setReturnDate(LocalDate.now());

        Book book = reservation.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookService.save(book);

        return toDTO(reservationRepository.save(reservation));
    }

    @Transactional
    public ReservationDTO cancelReservation(Long reservationId, String username) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        if (!reservation.getUser().getUsername().equals(username)) {
            throw new RuntimeException("Not authorized to cancel this reservation");
        }

        if (reservation.getStatus() == Reservation.Status.RETURNED ||
            reservation.getStatus() == Reservation.Status.CANCELLED) {
            throw new RuntimeException("Cannot cancel a completed reservation");
        }

        reservation.setStatus(Reservation.Status.CANCELLED);

        Book book = reservation.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookService.save(book);

        return toDTO(reservationRepository.save(reservation));
    }

    @Transactional
    public void markOverdueReservations() {
        List<Reservation> overdue = reservationRepository.findOverdueReservations(LocalDate.now());
        overdue.forEach(r -> r.setStatus(Reservation.Status.OVERDUE));
        reservationRepository.saveAll(overdue);
    }

    public Map<String, Long> getStats() {
        return Map.of(
                "total",    reservationRepository.count(),
                "active",   reservationRepository.countByStatus(Reservation.Status.ACTIVE),
                "returned", reservationRepository.countByStatus(Reservation.Status.RETURNED),
                "overdue",  reservationRepository.countByStatus(Reservation.Status.OVERDUE)
        );
    }

    private ReservationDTO toDTO(Reservation r) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(r.getId());
        dto.setBookId(r.getBook().getId());
        dto.setBookTitle(r.getBook().getTitle());
        dto.setBookAuthor(r.getBook().getAuthor());
        dto.setUsername(r.getUser().getUsername());
        dto.setUserFullName(r.getUser().getFullName());
        dto.setReservationDate(r.getReservationDate());
        dto.setDueDate(r.getDueDate());
        dto.setReturnDate(r.getReturnDate());
        dto.setStatus(r.getStatus().name());
        dto.setNotes(r.getNotes());
        return dto;
    }
}