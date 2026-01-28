package com.trainingcert.app.repository;

import com.trainingcert.app.entity.Certificate;
import com.trainingcert.app.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    Optional<Certificate> findByEnrollment(Enrollment enrollment);
    boolean existsByEnrollment(Enrollment enrollment);
}
