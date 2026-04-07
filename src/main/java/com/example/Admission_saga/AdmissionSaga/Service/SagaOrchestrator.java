package com.example.Admission_saga.AdmissionSaga.Service;

import com.example.Admission_saga.AdmissionSaga.Respository.EventRepository;
import com.example.Admission_saga.AdmissionSaga.Respository.SagaRepository;
import com.example.Admission_saga.AdmissionSaga.Security.SagaState;
import com.example.Admission_saga.AdmissionSaga.Security.SagaStatus;
import org.springframework.stereotype.Service;
@Service
public class SagaOrchestrator {

    private final SagaRepository repo;
    private final EventRepository eventRepo;
    private final ValidationService validation;
    private final PaymentService payment;
    private final DocumentService doc;

    public SagaOrchestrator(SagaRepository repo, EventRepository eventRepo,
                            ValidationService validation, PaymentService payment, DocumentService doc) {
        this.repo = repo;
        this.eventRepo = eventRepo;
        this.validation = validation;
        this.payment = payment;
        this.doc = doc;
    }

    public void process(Long id) {
        var saga = repo.findById(id).orElseThrow();

        try {
            switch (saga.getState()) {
                case VALIDATE_APPLICATION -> {
                    validation.validate(saga.getApplicationId());
                    saga.setState(SagaState.CONFIRM_FEE);
                }
                case CONFIRM_FEE -> {
                    payment.confirm(saga.getApplicationId());
                    saga.setState(SagaState.VERIFY_DOCUMENTS);
                }
                case VERIFY_DOCUMENTS -> {
                    doc.verify(saga.getApplicationId());
                    saga.setState(SagaState.FINAL_DECISION);
                }
                case FINAL_DECISION -> {
                    saga.setState(SagaState.COMPLETED);
                    saga.setStatus(SagaStatus.SUCCESS);
                }
                case COMPENSATING -> {
                    payment.refund(saga.getApplicationId());
                    doc.rollback(saga.getApplicationId());
                    saga.setState(SagaState.COMPENSATED);
                }
            }
        } catch (Exception e) {
            saga.setStatus(SagaStatus.FAILED);
            saga.setState(SagaState.COMPENSATING);
        }

        repo.save(saga);
    }
}
