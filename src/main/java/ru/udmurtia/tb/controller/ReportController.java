package ru.udmurtia.tb.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.udmurtia.tb.dto.CaseRecordFormDto;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.model.CaseRecord;
import ru.udmurtia.tb.repository.AppUserRepository;
import ru.udmurtia.tb.repository.CaseRecordRepository;
import ru.udmurtia.tb.service.CaseRecordService;

import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final CaseRecordRepository caseRecordRepository;
    private final CaseRecordService caseRecordService;
    private final AppUserRepository appUserRepository;

    public ReportController(CaseRecordRepository caseRecordRepository, CaseRecordService caseRecordService, AppUserRepository appUserRepository) {
        this.caseRecordRepository = caseRecordRepository;
        this.caseRecordService = caseRecordService;
        this.appUserRepository = appUserRepository;
    }

    @GetMapping
    public String listReports(Model model) {
        // В будущем здесь нужно будет фильтровать отчеты (врач видит только свои, админ - все)
        model.addAttribute("reports", caseRecordRepository.findAll());
        return "reports/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("form", new CaseRecordFormDto());
        return "reports/form";
    }

    @PostMapping("/new")
    public String createReport(@ModelAttribute("form") CaseRecordFormDto form,
                               @AuthenticationPrincipal UserDetails userDetails,
                               Model model) {
        // 1. Создаем сущность и копируем данные из формы
        CaseRecord record = new CaseRecord();
        record.setReportDate(form.getReportDate());
        record.setTotalOnDu(form.getTotalOnDu());
        record.setNewCases(form.getNewCases());
        record.setContactsCount(form.getContactsCount());
        record.setGduI(form.getGduI());
        record.setGduIIa(form.getGduIIa());
        record.setGduIIb(form.getGduIIb());
        record.setGduIII(form.getGduIII());
        record.setAmbTotal(form.getAmbTotal());
        record.setAmbVideo(form.getAmbVideo());
        record.setStatTotal(form.getStatTotal());
        record.setDayTotal(form.getDayTotal());
        record.setInterrupted(form.getInterrupted());

        // (Остальные поля режимов ХТ мы добавим позже для краткости, но вы можете скопировать их по аналогии)

        // 2. Привязываем к текущему пользователю
        AppUser currentUser = appUserRepository.findByUsername(userDetails.getUsername());
        record.setDoctor(currentUser);
        record.setDistrict(currentUser.getDistrict());

        // 3. Запускаем валидацию
        ValidationResult validation = caseRecordService.validate(record);

        if (validation.hasErrors()) {
            model.addAttribute("errors", validation.errors());
            model.addAttribute("warnings", validation.warnings());
            return "reports/form"; // Возвращаемся на форму с ошибками
        }

        // 4. Если ошибок нет — сохраняем в базу!
        caseRecordService.save(record);

        // 5. Перенаправляем на список с сообщением об успехе
        return "redirect:/reports?success";
    }
}