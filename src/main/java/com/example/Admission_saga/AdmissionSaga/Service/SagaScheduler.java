package com.example.Admission_saga.AdmissionSaga.Service;

import com.example.Admission_saga.AdmissionSaga.Respository.SagaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SagaScheduler {

    private final SagaRepository repo;
    private final SagaOrchestrator orchestrator;

    public SagaScheduler(SagaRepository repo, SagaOrchestrator orchestrator) {
        this.repo = repo;
        this.orchestrator = orchestrator;
    }

    @Scheduled(fixedDelay = 60000)
    public void run() {
        repo.findAll().forEach(s -> orchestrator.process(s.getId()));
    }
}
