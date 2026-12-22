package ru.udmurtia.tb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.udmurtia.tb.repository.AuditLogRepository;
import org.springframework.data.domain.Sort;

@Controller
@RequestMapping("/admin/audit")
public class AuditController {

    private final AuditLogRepository auditLogRepository;

    public AuditController(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @GetMapping
    public String viewAuditLog(Model model) {
        model.addAttribute("logs", auditLogRepository.findAll(Sort.by(Sort.Direction.DESC, "timestamp")));
        return "admin/audit";
    }
}