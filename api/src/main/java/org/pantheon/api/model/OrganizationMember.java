package org.pantheon.api.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AccessLevel;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.pantheon.api.enums.OrganizationRole;
import org.pantheon.api.model.id.OrganizationMemberId;

import java.time.Instant;

@Entity
@Table(name = "organization_members")
@IdClass(OrganizationMemberId.class)
@NoArgsConstructor
@Getter
@Setter
public class OrganizationMember {
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @Setter(AccessLevel.NONE)
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organization_id", nullable = false)
    @Setter(AccessLevel.NONE)
    private Organization organization;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(nullable = false, name = "role")
    private OrganizationRole role;

    @CreationTimestamp
    @Column(name = "joined_at", nullable = false, updatable = false)
    private Instant joinedAt;

    public OrganizationMember(User user,
                              Organization organization,
                              OrganizationRole organizationRole) {
        this.user = user;
        this.organization = organization;
        this.role = organizationRole;
    }
}
