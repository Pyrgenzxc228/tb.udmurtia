package ru.udmurtia.tb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.udmurtia.tb.model.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}