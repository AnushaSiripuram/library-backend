package com.library.controller;

import com.library.dto.ReservationDTO;
import com.library.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/book/{bookId}")
    public ResponseEntity<ReservationDTO> reserve(
            @PathVariable Long bookId, Principal principal) {
        return ResponseEntity.ok(
                reservationService.createReservation(bookId, principal.getName()));
    }

    @GetMapping("/my")
    public ResponseEntity<List<ReservationDTO>> myReservations(Principal principal) {
        return ResponseEntity.ok(
                reservationService.getUserReservations(principal.getName()));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ReservationDTO> cancel(
            @PathVariable Long id, Principal principal) {
        return ResponseEntity.ok(
                reservationService.cancelReservation(id, principal.getName()));
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ReservationDTO>> allReservations() {
        return ResponseEntity.ok(reservationService.getAllReservations());
    }

    @PostMapping("/{id}/return")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ReservationDTO> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.returnBook(id));
    }

    @GetMapping("/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> stats() {
        return ResponseEntity.ok(reservationService.getStats());
    }
}