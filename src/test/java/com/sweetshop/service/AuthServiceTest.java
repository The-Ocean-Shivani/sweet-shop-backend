package com.sweetshop.service;

import com.sweetshop.config.JwtUtil;
import com.sweetshop.dto.LoginRequest;
import com.sweetshop.entity.User;
import com.sweetshop.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldLoginSuccessfully() {
        LoginRequest request = new LoginRequest();
        request.setUsername("shivani");
        request.setPassword("1234");

        User user = User.builder()
                .username("shivani")
                .password("encoded")
                .role("ROLE_USER")
                .build();

        when(userRepository.findByUsername("shivani"))
                .thenReturn(Optional.of(user));
        when(passwordEncoder.matches("1234", "encoded"))
                .thenReturn(true);
        when(jwtUtil.generateToken(any(), any()))
                .thenReturn("token");

        String token = authService.login(request);

        assertNotNull(token);
    }
}
