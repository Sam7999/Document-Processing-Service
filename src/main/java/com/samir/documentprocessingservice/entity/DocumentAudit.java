package com.samir.documentprocessingservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "document_audit")
@Data
public class DocumentAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String fileName;
    private String s3Location;
    private LocalDateTime uploadTime;
    private String status;
}
