package com.practice.security.service;

import com.practice.security.dto.UserRegisterRequestDto;
import com.practice.security.dto.UserRegisterResponseDto;
import com.practice.security.entity.Role;
import com.practice.security.entity.User;
import com.practice.security.repository.RoleRepository;
import com.practice.security.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;

    public AuthService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto registerRequestDto) {
        User user = new User();
        user.setUserName(registerRequestDto.getUsername());

        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        user.setPassword(
                passwordEncoder.encode(registerRequestDto.getPassword())
        );

        Role role = roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);
        userRepository.save(user);

        return UserRegisterResponseDto.builder().username(user.getUserName()).build();
    }
}
