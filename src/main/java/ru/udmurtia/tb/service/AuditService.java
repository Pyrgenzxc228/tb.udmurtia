package ru.udmurtia.tb.service;

import org.springframework.stereotype.Service;
import ru.udmurtia.tb.model.AuditLog;
import ru.udmurtia.tb.repository.AuditLogRepository;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void log(String username, String action, String entityType, Long entityId, String details) {
        AuditLog log = new AuditLog();
        log.setUsername(username);
        log.setAction(action);
        log.setEntityType(entityType);
        log.setEntityId(entityId);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        repository.save(log);
    }
}