package org.pantheon.api.model.id;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class CampaignPermissionId implements Serializable {
    private Long user;
    private Long campaign;
}
