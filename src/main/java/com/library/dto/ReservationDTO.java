package com.library.dto;

import java.time.LocalDate;

public class ReservationDTO {

    private Long id;
    private Long bookId;
    private String bookTitle;
    private String bookAuthor;
    private String username;
    private String userFullName;
    private LocalDate reservationDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
    private String notes;

    public ReservationDTO() {}

    public Long getId() { return id; }
    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getBookAuthor() { return bookAuthor; }
    public String getUsername() { return username; }
    public String getUserFullName() { return userFullName; }
    public LocalDate getReservationDate() { return reservationDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public String getStatus() { return status; }
    public String getNotes() { return notes; }

    public void setId(Long id) { this.id = id; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public void setBookAuthor(String bookAuthor) { this.bookAuthor = bookAuthor; }
    public void setUsername(String username) { this.username = username; }
    public void setUserFullName(String userFullName) { this.userFullName = userFullName; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public void setStatus(String status) { this.status = status; }
    public void setNotes(String notes) { this.notes = notes; }
}