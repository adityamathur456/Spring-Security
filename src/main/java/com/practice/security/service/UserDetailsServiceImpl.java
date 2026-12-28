package com.practice.security.service;

import com.practice.security.entity.User;
import com.practice.security.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUserName(username).orElseThrow(
                () -> new UsernameNotFoundException("User not found with username " + username)
        );

        System.out.println("User found: " + user.getUserName());
        System.out.println("User enabled: " + user.isEnabled());
        System.out.println("User roles: " + user.getRoles());

        return org.springframework.security.core.userdetails.User
                .builder()
                .username(user.getUserName())
                .password(user.getPassword())
                .authorities(user.getRoles()
                                 .stream()
                                 .map(role -> new SimpleGrantedAuthority(role.getName()))
                                 .toList())
                .disabled(!user.isEnabled())
                .build();
    }
}
