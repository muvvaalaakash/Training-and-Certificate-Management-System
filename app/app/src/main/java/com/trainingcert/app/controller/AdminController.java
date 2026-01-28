package com.trainingcert.app.controller;

import com.trainingcert.app.entity.Enrollment;
import com.trainingcert.app.entity.EnrollmentStatus;
import com.trainingcert.app.repository.EnrollmentRepository;
import com.trainingcert.app.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CertificateService certificateService;

    @GetMapping("/enrollments")
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
    @PutMapping("/enrollments/{id}/complete")
    public Enrollment markCompleted(@PathVariable Long id) {

        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        if (enrollment.getStatus().equals("COMPLETED")) {
            throw new RuntimeException("Course already completed");
        }

        enrollment.setStatus(EnrollmentStatus.valueOf("COMPLETED"));
        return enrollmentRepository.save(enrollment);
    }



}
