package com.example.Admission_saga.AdmissionSaga.Controller;

import com.example.Admission_saga.AdmissionSaga.Respository.UserRepository;
import com.example.Admission_saga.AdmissionSaga.Security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;
    private final JwtUtil jwt;

    public AuthController(UserRepository repo, JwtUtil jwt) {
        this.repo = repo;
        this.jwt = jwt;
    }

    @PostMapping("/login")
    public String login(String username, String password) {

        var user = repo.findByUsername(username).orElseThrow();

        if (!new BCryptPasswordEncoder().matches(password, user.getPassword())) {
            throw new RuntimeException("Bad credentials");
        }

        return jwt.generate(username,
                user.getRoles().stream().map(Enum::name).toList());
    }
}