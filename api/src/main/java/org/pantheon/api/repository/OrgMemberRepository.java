package org.pantheon.api.repository;

import org.pantheon.api.model.OrganizationMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrgMemberRepository extends JpaRepository<OrganizationMember, Long> {

}
