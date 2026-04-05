package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(nullable = false)
    private LocalDate reservationDate;

    private LocalDate dueDate;
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    private String notes;

    public enum Status { PENDING, ACTIVE, RETURNED, CANCELLED, OVERDUE }

    public Reservation() {}

    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public Book getBook() { return book; }
    public LocalDate getReservationDate() { return reservationDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public Status getStatus() { return status; }
    public String getNotes() { return notes; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setBook(Book book) { this.book = book; }
    public void setReservationDate(LocalDate d) { this.reservationDate = d; }
    public void setDueDate(LocalDate d) { this.dueDate = d; }
    public void setReturnDate(LocalDate d) { this.returnDate = d; }
    public void setStatus(Status status) { this.status = status; }
    public void setNotes(String notes) { this.notes = notes; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private User user;
        private Book book;
        private LocalDate reservationDate;
        private LocalDate dueDate;
        private LocalDate returnDate;
        private Status status = Status.PENDING;
        private String notes;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder user(User u) { this.user = u; return this; }
        public Builder book(Book b) { this.book = b; return this; }
        public Builder reservationDate(LocalDate d) { this.reservationDate = d; return this; }
        public Builder dueDate(LocalDate d) { this.dueDate = d; return this; }
        public Builder returnDate(LocalDate d) { this.returnDate = d; return this; }
        public Builder status(Status s) { this.status = s; return this; }
        public Builder notes(String n) { this.notes = n; return this; }

        public Reservation build() {
            Reservation r = new Reservation();
            r.id = this.id;
            r.user = this.user;
            r.book = this.book;
            r.reservationDate = this.reservationDate;
            r.dueDate = this.dueDate;
            r.returnDate = this.returnDate;
            r.status = this.status;
            r.notes = this.notes;
            return r;
        }
    }
}