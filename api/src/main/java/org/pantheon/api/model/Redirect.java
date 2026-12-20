package org.pantheon.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "redirect")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Redirect {
    @Id
    @Column(name = "id", length = 14, nullable = false)
    @Setter(AccessLevel.NONE)
    private String id;

    @Column(name = "long_url", nullable = false)
    private String longUrl;

    @Column(name="title", nullable = false)
    private String title;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    @JoinColumn(name = "created_by", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private User createdBy;

    @Column(name = "expires_at")
    private Instant expiresAt;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;
}
