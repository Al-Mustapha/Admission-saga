package com.example.Admission_saga.AdmissionSaga.Respository;

import com.example.Admission_saga.AdmissionSaga.Entity.AdmissionSaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SagaRepository extends JpaRepository<AdmissionSaga, Long> {}
