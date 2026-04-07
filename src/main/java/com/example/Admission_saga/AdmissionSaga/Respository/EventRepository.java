package com.example.Admission_saga.AdmissionSaga.Respository;

import com.example.Admission_saga.AdmissionSaga.Entity.SagaEventLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<SagaEventLog, Long> {
    List<SagaEventLog> findBySagaId(Long id);
}
