package org.pantheon.api.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.pantheon.api.enums.CampaignAccessLevel;
import org.pantheon.api.model.id.CampaignPermissionId;

import java.time.Instant;

@Entity
@Table(name = "campaign_permissions")
@IdClass(CampaignPermissionId.class)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CampaignPermission {
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @Setter(AccessLevel.NONE)
    private User user;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "campaign_id", nullable = false)
    @Setter(AccessLevel.NONE)
    private Campaign campaign;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "access_level", nullable = false, columnDefinition = "campaign_access_level")
    private CampaignAccessLevel accessLevel = CampaignAccessLevel.READ;

    @CreationTimestamp
    @Column(name = "authorized_at", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private Instant authorizedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "authorized_by", nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private User authorizedBy;
}