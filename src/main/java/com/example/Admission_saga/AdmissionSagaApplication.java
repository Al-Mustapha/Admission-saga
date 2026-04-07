package com.example.Admission_saga;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class AdmissionSagaApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdmissionSagaApplication.class, args);
	}

}
