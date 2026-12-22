package org.pantheon.api.service;

import lombok.RequiredArgsConstructor;
import org.pantheon.api.dto.org.OrgCreationRequest;
import org.pantheon.api.dto.org.OrgCreationResponse;
import org.pantheon.api.enums.OrganizationRole;
import org.pantheon.api.model.Organization;
import org.pantheon.api.model.OrganizationMember;
import org.pantheon.api.model.User;
import org.pantheon.api.repository.OrgMemberRepository;
import org.pantheon.api.repository.OrgRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrgService {

    private final OrgRepository organizationRepository;
    private final OrgMemberRepository orgMemberRepository;

    public OrgCreationResponse createOrganization(OrgCreationRequest request, User user) {
        Organization newOrg = new Organization();
        newOrg.setOrganizationName(request.organizationName());
        newOrg.setCreatedBy(user);
        OrganizationMember organizationMember = new OrganizationMember(
                user,
                newOrg,
                OrganizationRole.OWNER
        );
        organizationRepository.save(newOrg);
        orgMemberRepository.save(organizationMember);
        return new OrgCreationResponse("Success");
    }

//    public void deleteOrg(OrgDeletionRequest request, User user) {
//
//    }
}
