package com.example.Admission_saga.AdmissionSaga.Respository;

import com.example.Admission_saga.AdmissionSaga.Entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
