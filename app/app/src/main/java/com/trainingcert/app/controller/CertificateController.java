package com.trainingcert.app.controller;

import com.trainingcert.app.entity.*;
import com.trainingcert.app.repository.*;
import com.trainingcert.app.service.CertificateService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final EnrollmentRepository enrollmentRepository;
    private final CertificateRepository certificateRepository;
    private final CertificateService certificateService;

    public CertificateController(
            EnrollmentRepository enrollmentRepository,
            CertificateRepository certificateRepository,
            CertificateService certificateService) {
        this.enrollmentRepository = enrollmentRepository;
        this.certificateRepository = certificateRepository;
        this.certificateService = certificateService;
    }

    @PostMapping("/{enrollmentId}")
    public Certificate generateCertificate(@PathVariable Long enrollmentId) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Enrollment not found"));

        if (enrollment.getStatus() != EnrollmentStatus.COMPLETED) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Course not completed. Certificate cannot be generated"
            );
        }

        if (certificateRepository.existsByEnrollment(enrollment)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Certificate already generated for this enrollment"
            );
        }

        String filePath = certificateService.generateCertificate(enrollment);

        Certificate certificate = new Certificate();
        certificate.setEnrollment(enrollment);
        certificate.setFilePath(filePath);
        certificate.setIssuedDate(LocalDate.now());

        return certificateRepository.save(certificate);
    }

}
