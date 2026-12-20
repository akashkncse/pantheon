package org.pantheon.api.security;

import lombok.RequiredArgsConstructor;
import org.pantheon.api.model.User;
import org.pantheon.api.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@RequiredArgsConstructor
public class PantheonUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        PantheonUserDetails userDetails = new PantheonUserDetails(user.getUsername(),
                                                                user.getPasswordHash());
        return userDetails;
    }
}
