package com.tpse86.student_funding_portal.repository;

import com.tpse86.student_funding_portal.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

}
