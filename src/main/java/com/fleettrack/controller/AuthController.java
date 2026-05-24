package com.fleettrack.controller;
import com.fleettrack.dto.LoginRequest;
import com.fleettrack.dto.RegisterRequest;
import com.fleettrack.entity.UserEntity;
import com.fleettrack.repository.UserRepository;
import com.fleettrack.service.AuthService;
import com.fleettrack.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtUtil jwtUtil;
    private final AuthService authService;
    private final UserRepository userRepository;

@PostMapping("/login")
public String login(@RequestBody LoginRequest request) {
    UserEntity user = userRepository.findByName(request.getName())
            .orElseThrow(() -> new RuntimeException("User not found"));
    return jwtUtil.generateToken(user.getName(), String.valueOf(user.getRole()));
}
@PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }
}
