package com.fleettrack.service;
import com.fleettrack.dto.LoginRequest;
import com.fleettrack.dto.RegisterRequest;
import com.fleettrack.entity.UserEntity;
import com.fleettrack.enums.Role;
import com.fleettrack.repository.UserRepository;
import com.fleettrack.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public String login(LoginRequest request) {
        UserEntity user = userRepository.findByName(request.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");

        }
        return jwtUtil.generateToken(
                user.getName(),
                String.valueOf(user.getRole())
        );
    }
    public String register(RegisterRequest request) {
        if (userRepository.findByName(request.getName()).isPresent()) {
            return "User already exists";
        }
        UserEntity user = new UserEntity();
        user.setName(request.getName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole()));
        userRepository.save(user);
        return "User registered successfully";
    }
}
