package com.example.Admission_saga.AdmissionSaga.Controller;

import com.example.Admission_saga.AdmissionSaga.Entity.AppUser;
import com.example.Admission_saga.AdmissionSaga.Respository.UserRepository;
import com.example.Admission_saga.AdmissionSaga.Security.JwtUtil;
import com.example.Admission_saga.AdmissionSaga.Security.Role;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository repo;

    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwt;

    public AuthController(UserRepository repo, JwtUtil jwt, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.jwt = jwt;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username, @RequestParam("password") String password) {

        var user = repo.findByUsername(username).orElseThrow();

        if (!new BCryptPasswordEncoder().matches(password, user.getPassword())) {
            throw new RuntimeException("Bad credentials");
        }

        return jwt.generate(username,
                user.getRoles().stream().map(Enum::name).toList());
    }

    @PostMapping("addUser")
    public String addUser(@RequestParam("username") String username,
                          @RequestParam("password") String password){
        AppUser appUser = new AppUser();
        appUser.setUsername(username);
        appUser.setPassword(passwordEncoder.encode(password));
        appUser.setRoles(Collections.singleton(Role.ROLE_AUDITOR));
        repo.save(appUser);
        return "User added";
    }
}