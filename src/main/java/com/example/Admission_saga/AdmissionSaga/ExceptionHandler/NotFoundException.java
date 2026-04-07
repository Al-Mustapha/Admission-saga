package com.example.Admission_saga.AdmissionSaga.ExceptionHandler;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String msg) {
        super(msg);
    }
}
