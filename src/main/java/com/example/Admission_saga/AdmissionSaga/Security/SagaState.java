package com.example.Admission_saga.AdmissionSaga.Security;

public enum SagaState {
    VALIDATE_APPLICATION,
    CONFIRM_FEE,
    VERIFY_DOCUMENTS,
    FINAL_DECISION,
    COMPLETED,
    FAILED,
    COMPENSATING,
    COMPENSATED
}
