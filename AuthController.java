package com.example.crimeanalytics.controller;

import com.example.crimeanalytics.model.User;
import com.example.crimeanalytics.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ---------- LOGIN PAGE ----------
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ---------- DASHBOARD ----------
    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    // ---------- REGISTER PAGE ----------
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // ---------- REGISTER USER ----------
    @PostMapping("/register")
    public String registerUser(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password) {

        if (userRepository.findByEmail(email).isPresent()) {
            return "redirect:/register?error";
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);

        return "redirect:/login?success";
    }
}
