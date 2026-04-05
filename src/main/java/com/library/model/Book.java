package com.library.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(unique = true)
    private String isbn;

    private String genre;
    private String description;

    @Column(nullable = false)
    private int totalCopies;

    @Column(nullable = false)
    private int availableCopies;

    private String coverImageUrl;

    @Column(nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations;

    public Book() {}

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public String getGenre() { return genre; }
    public String getDescription() { return description; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public String getCoverImageUrl() { return coverImageUrl; }
    public boolean isActive() { return active; }
    public List<Reservation> getReservations() { return reservations; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDescription(String description) { this.description = description; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }
    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }
    public void setCoverImageUrl(String coverImageUrl) { this.coverImageUrl = coverImageUrl; }
    public void setActive(boolean active) { this.active = active; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private String genre;
        private String description;
        private int totalCopies;
        private int availableCopies;
        private String coverImageUrl;
        private boolean active = true;
        private List<Reservation> reservations;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder title(String t) { this.title = t; return this; }
        public Builder author(String a) { this.author = a; return this; }
        public Builder isbn(String i) { this.isbn = i; return this; }
        public Builder genre(String g) { this.genre = g; return this; }
        public Builder description(String d) { this.description = d; return this; }
        public Builder totalCopies(int t) { this.totalCopies = t; return this; }
        public Builder availableCopies(int a) { this.availableCopies = a; return this; }
        public Builder coverImageUrl(String c) { this.coverImageUrl = c; return this; }
        public Builder active(boolean a) { this.active = a; return this; }
        public Builder reservations(List<Reservation> r) { this.reservations = r; return this; }

        public Book build() {
            Book b = new Book();
            b.id = this.id;
            b.title = this.title;
            b.author = this.author;
            b.isbn = this.isbn;
            b.genre = this.genre;
            b.description = this.description;
            b.totalCopies = this.totalCopies;
            b.availableCopies = this.availableCopies;
            b.coverImageUrl = this.coverImageUrl;
            b.active = this.active;
            b.reservations = this.reservations;
            return b;
        }
    }
}