package org.pantheon.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 64, unique = true)
    private String username;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(name = "email_verified_at")
    private Instant emailVerifiedAt;
    @Column(name = "password_hash")
    private String passwordHash;
}
