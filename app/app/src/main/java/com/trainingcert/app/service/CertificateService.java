package com.trainingcert.app.service;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.trainingcert.app.entity.Enrollment;
import com.trainingcert.app.entity.EnrollmentStatus;
import com.trainingcert.app.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
@Service
public class CertificateService {

    @Autowired
    private CertificateRepository certificateRepository;

    public String generateCertificate(Enrollment enrollment) {

        // 1. Check completion
        if (enrollment.getStatus() != EnrollmentStatus.COMPLETED) {
            throw new RuntimeException("Course not completed. Certificate cannot be generated.");
        }


        // 2. Prevent duplicate certificates
        if (certificateRepository.existsByEnrollment(enrollment)) {
            throw new RuntimeException("Certificate already generated for this course.");
        }

        try {
            String fileName = enrollment.getUser().getName() + "_" +
                    enrollment.getCourse().getName() + "_Certificate.pdf";

            String directory = "certificates";
            File dir = new File(directory);
            if (!dir.exists()) dir.mkdir();

            String filePath = directory + "/" + fileName;

            PdfWriter writer = new PdfWriter(filePath);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("CERTIFICATE OF COMPLETION").setBold());
            document.add(new Paragraph(" "));
            document.add(new Paragraph(
                    "This is to certify that " +
                            enrollment.getUser().getName() +
                            " has successfully completed the course " +
                            enrollment.getCourse().getName()
            ));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Issued on: " + LocalDate.now()));

            document.close();

            return filePath;

        } catch (Exception e) {
            throw new RuntimeException("Error generating certificate", e);
        }
    }
}

