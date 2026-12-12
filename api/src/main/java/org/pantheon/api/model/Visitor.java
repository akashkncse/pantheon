package org.pantheon.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "visitor")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Visitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;


    @Column(name = "first_seen_at", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant firstSeenAt;

    @Column(name = "last_seen_at", nullable = false)
    private Instant lastSeenAt;

    @PrePersist
    private void initializeTimestamps() {
        Instant now = Instant.now();
        firstSeenAt = now;

        if (lastSeenAt == null) {
            lastSeenAt = now;
        }
    }
}
