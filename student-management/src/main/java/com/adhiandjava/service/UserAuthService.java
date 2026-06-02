package com.adhiandjava.service;

import com.adhiandjava.entity.User;
import com.adhiandjava.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserAuthService implements UserDetailsService {

    @Autowired
    UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User> user = userRepo.findByUsername(username);

        if (user.isPresent()) {
            User dbUser = user.get();
            return org.springframework.security.core.userdetails.User
                    .withUsername(dbUser.getUsername())
                    .password(dbUser.getPassword())
                    .roles(dbUser.getRole()) // ADMIN → ROLE_ADMIN automatically
                    .build();
        }

        throw new UsernameNotFoundException("User not found: " + username);
    }
}
