package org.pantheon.api.repository;

import org.pantheon.api.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrgRepository extends JpaRepository<Organization, Long> {
}
