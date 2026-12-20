package org.pantheon.api.security;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;


@AllArgsConstructor
public class PantheonUserDetails implements UserDetails {
    private String passwordHash;
    private String username;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(
        );
    }
    @Override
    public @Nullable String getPassword() {
        return passwordHash;
    }
    @Override
    public String getUsername() {
        return username;
    }
}
