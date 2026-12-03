package io.casehub.aml.testsupport;

import io.casehub.platform.api.identity.GroupMember;
import io.casehub.platform.api.identity.GroupMembershipProvider;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Test-only group membership: every actor belongs to the groups listed in
 * {@code casehub.platform.principal.groups}.
 *
 * <p>casehub-work resolves a claimant's groups through
 * {@link GroupMembershipProvider#groupsOf} (not the current principal), so the
 * platform's default {@code MockGroupMembershipProvider} (no groups) made every
 * claim on a group-candidate WorkItem fail. This keeps the tests' existing
 * "grant all AML groups" configuration effective. Displaces the {@code @DefaultBean}.
 */
@ApplicationScoped
public class ConfiguredGroupMembershipProvider implements GroupMembershipProvider {

    private final List<String> groups;

    public ConfiguredGroupMembershipProvider(
            @ConfigProperty(name = "casehub.platform.principal.groups") Optional<List<String>> groups) {
        this.groups = List.copyOf(groups.orElse(List.of()));
    }

    @Override
    public Set<GroupMember> membersOf(String groupName, String tenancyId) {
        return Set.of();
    }

    @Override
    public List<String> groupsOf(String actorId, String tenancyId) {
        return groups;
    }
}
