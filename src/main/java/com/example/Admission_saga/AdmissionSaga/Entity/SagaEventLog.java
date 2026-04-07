package com.example.Admission_saga.AdmissionSaga.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SagaEventLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sagaId;
    private String step;
    private String status;

    private LocalDateTime createdAt;
}
