package com.samir.documentprocessingservice.repository;

import com.samir.documentprocessingservice.entity.DocumentAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentAuditRepository extends JpaRepository<DocumentAudit, Long> {
}
