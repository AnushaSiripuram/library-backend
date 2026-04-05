package com.library.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String fullName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations;

    public enum Role { USER, ADMIN }

    public User() {}

    // Getters
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public Role getRole() { return role; }
    public List<Reservation> getReservations() { return reservations; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setEmail(String email) { this.email = email; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setRole(Role role) { this.role = role; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String username;
        private String password;
        private String email;
        private String fullName;
        private Role role = Role.USER;
        private List<Reservation> reservations;

        public Builder id(Long id) { this.id = id; return this; }
        public Builder username(String u) { this.username = u; return this; }
        public Builder password(String p) { this.password = p; return this; }
        public Builder email(String e) { this.email = e; return this; }
        public Builder fullName(String f) { this.fullName = f; return this; }
        public Builder role(Role r) { this.role = r; return this; }
        public Builder reservations(List<Reservation> r) { this.reservations = r; return this; }

        public User build() {
            User u = new User();
            u.id = this.id;
            u.username = this.username;
            u.password = this.password;
            u.email = this.email;
            u.fullName = this.fullName;
            u.role = this.role;
            u.reservations = this.reservations;
            return u;
        }
    }
}