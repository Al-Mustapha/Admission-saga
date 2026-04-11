package com.example.Admission_saga.AdmissionSaga.Controller;

import com.example.Admission_saga.AdmissionSaga.Entity.AdmissionSaga;
import com.example.Admission_saga.AdmissionSaga.Entity.SagaEventLog;
import com.example.Admission_saga.AdmissionSaga.Respository.EventRepository;
import com.example.Admission_saga.AdmissionSaga.Respository.SagaRepository;
import com.example.Admission_saga.AdmissionSaga.Security.SagaState;
import com.example.Admission_saga.AdmissionSaga.Security.SagaStatus;
import com.example.Admission_saga.AdmissionSaga.Service.SagaOrchestrator;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sagas")
public class SagaController {

    private final SagaRepository repo;
    private final EventRepository eventRepo;
    private final SagaOrchestrator orchestrator;

    public SagaController(SagaRepository repo, EventRepository eventRepo, SagaOrchestrator orchestrator) {
        this.repo = repo;
        this.eventRepo = eventRepo;
        this.orchestrator = orchestrator;
    }

    @PostMapping
    public AdmissionSaga start(Long applicationId) {

        var saga = new AdmissionSaga();
        saga.setApplicationId(applicationId);
        saga.setState(SagaState.VALIDATE_APPLICATION);
        saga.setStatus(SagaStatus.IN_PROGRESS);
        saga.setCreatedAt(LocalDateTime.now());
        repo.save(saga);
        orchestrator.process(saga.getId());
        return saga;
    }

    @GetMapping("/{id}")
    public AdmissionSaga get(@PathVariable("id") Long id) {
        return repo.findById(id).orElseThrow();
    }

    @GetMapping("/{id}/events")
    public List<SagaEventLog> events(@PathVariable("id") Long id) {
        return eventRepo.findBySagaId(id);
    }

    @PostMapping("/{id}/override")
    public String override(@PathVariable("id") Long id) {
        var saga = repo.findById(id).orElseThrow();
        saga.setState(SagaState.COMPENSATING);
        repo.save(saga);
        orchestrator.process(id);
        return "done";
    }
}
