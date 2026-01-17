package com.example.crimeanalytics.service;

import com.example.crimeanalytics.dto.RegisterRequest;
import com.example.crimeanalytics.model.User;
import com.example.crimeanalytics.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ---------- REGISTER ----------
    public boolean register(RegisterRequest req) {

        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            return false; // email already exists
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));

        userRepository.save(user);
        return true;
    }

    // ---------- LOGIN ----------
    // ❗ NO LOGIN METHOD NEEDED HERE
    // Spring Security handles login automatically

    // ---------- LOGOUT ----------
    // ❗ NO LOGOUT METHOD NEEDED HERE
    // Spring Security handles logout automatically

    // ---------- DASHBOARD DATA ----------
    public Object getDashboardData() {
        return java.util.Map.of(
                "cases", 120,
                "openCases", 45,
                "closedCases", 75
        );
    }
}
