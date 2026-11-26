package ru.udmurtia.tb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.udmurtia.tb.repository.CaseRecordRepository;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final CaseRecordRepository caseRecordRepository;

    public ReportController(CaseRecordRepository caseRecordRepository) {
        this.caseRecordRepository = caseRecordRepository;
    }

    // Страница со списком всех отчетов
    @GetMapping
    public String listReports(Model model) {
        // Пока просто передаем все отчеты из базы
        model.addAttribute("reports", caseRecordRepository.findAll());
        return "reports/list";
    }

    // Страница создания нового отчета (форма)
    @GetMapping("/new")
    public String showCreateForm() {
        return "reports/form";
    }
}