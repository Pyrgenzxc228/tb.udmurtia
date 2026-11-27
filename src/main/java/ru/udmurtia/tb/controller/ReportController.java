package ru.udmurtia.tb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.udmurtia.tb.dto.CaseRecordFormDto;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;
import ru.udmurtia.tb.repository.CaseRecordRepository;
import ru.udmurtia.tb.service.CaseRecordService;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final CaseRecordRepository caseRecordRepository;
    private final CaseRecordService caseRecordService;

    public ReportController(CaseRecordRepository caseRecordRepository, CaseRecordService caseRecordService) {
        this.caseRecordRepository = caseRecordRepository;
        this.caseRecordService = caseRecordService;
    }

    @GetMapping
    public String listReports(Model model) {
        model.addAttribute("reports", caseRecordRepository.findAll());
        return "reports/list";
    }

    // Показываем пустую форму
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("form", new CaseRecordFormDto());
        return "reports/form";
    }

    // Обрабатываем отправку формы
    @PostMapping("/new")
    public String createReport(@ModelAttribute("form") CaseRecordFormDto form, Model model) {
        // Пока для теста просто создадим объект без привязки к врачу и району
        CaseRecord record = new CaseRecord();
        record.setReportDate(form.getReportDate());
        record.setTotalOnDu(form.getTotalOnDu());
        record.setNewCases(form.getNewCases());
        record.setContactsCount(form.getContactsCount());
        record.setGduI(form.getGduI());
        // ... копируем остальные поля ...

        // 1. Запускаем валидацию
        ValidationResult validation = caseRecordService.validate(record);

        // 2. Если есть критические ошибки — возвращаем форму обратно с ошибками
        if (validation.hasErrors()) {
            model.addAttribute("errors", validation.errors());
            model.addAttribute("warnings", validation.warnings());
            return "reports/form"; // Возвращаемся на ту же страницу
        }

        // 3. Если ошибок нет — сохраняем и идем к списку
        // (В будущем мы здесь добавим привязку врача и района)
        // caseRecordService.save(record);

        return "redirect:/reports";
    }
}