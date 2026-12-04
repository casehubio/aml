package io.casehub.aml;

import io.casehub.platform.api.identity.GroupMember;
import io.casehub.platform.api.identity.GroupMembershipProvider;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Alternative;
import jakarta.annotation.Priority;
import java.util.List;
import java.util.Set;

/**
 * Test GroupMembershipProvider that grants all AML groups to any claimant.
 * casehub-work enforces candidate eligibility on claim — test actors need
 * group membership to claim WorkItems with candidateGroups.
 */
@ApplicationScoped
@Alternative
@Priority(100)
public class TestGroupMembershipProvider implements GroupMembershipProvider {

    private static final List<String> ALL_GROUPS =
            List.of("aml-mlro", "aml-compliance", "aml-senior-compliance", "compliance-officers");

    @Override
    public Set<GroupMember> membersOf(String groupName, String tenancyId) {
        return Set.of();
    }

    @Override
    public List<String> groupsOf(String actorId, String tenancyId) {
        return ALL_GROUPS;
    }
}
