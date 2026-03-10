package com.samir.documentprocessingservice.controller;

import com.samir.documentprocessingservice.dto.UploadRequest;
import com.samir.documentprocessingservice.entity.DocumentAudit;
import com.samir.documentprocessingservice.repository.DocumentAuditRepository;
import com.samir.documentprocessingservice.service.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DocumentController {

    private final S3Service s3Service;
    private final DocumentAuditRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestBody UploadRequest request) {

        byte[] fileBytes = Base64.getDecoder().decode(request.getDocument());

        String fileName = UUID.randomUUID() + "-" + request.getFileName();

        String s3Path = s3Service.uploadFile(fileName, fileBytes);

        DocumentAudit audit = new DocumentAudit();
        audit.setCustomerId(request.getCustomerId());
        audit.setFileName(fileName);
        audit.setS3Location(s3Path);
        audit.setUploadTime(LocalDateTime.now());
        audit.setStatus("SUCCESS");

        repository.save(audit);

        return ResponseEntity.ok("File uploaded successfully");
    }
}












//@PostMapping("/upload")
//public ResponseEntity<String> upload(@RequestBody UploadRequest request) {
//
//    String fileName = UUID.randomUUID() + "-" + request.getFileName();
//    String s3Path = null;
//    String status;
//
//    try {
//
//        byte[] fileBytes = Base64.getDecoder().decode(request.getDocument());
//
//        s3Path = s3Service.uploadFile(fileName, fileBytes);
//
//        status = "SUCCESS";
//
//    } catch (Exception e) {
//
//        status = "FAILED";
//
//        System.out.println("Error uploading file to S3: " + e.getMessage());
//    }
//
//    DocumentAudit audit = new DocumentAudit();
//    audit.setCustomerId(request.getCustomerId());
//    audit.setFileName(fileName);
//    audit.setS3Location(s3Path);
//    audit.setUploadTime(LocalDateTime.now());
//    audit.setStatus(status);
//
//    repository.save(audit);
//
//    if ("FAILED".equals(status)) {
//        return ResponseEntity.status(500).body("Upload failed");
//    }
//
//    return ResponseEntity.ok("File uploaded successfully");
//}