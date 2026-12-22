package ru.udmurtia.tb.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.udmurtia.tb.dto.CaseRecordFormDto;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.model.CaseRecord;
import ru.udmurtia.tb.repository.AppUserRepository;
import ru.udmurtia.tb.repository.CaseRecordRepository;
import ru.udmurtia.tb.service.AuditService;
import ru.udmurtia.tb.service.CaseRecordService;
import ru.udmurtia.tb.service.DocxService;
import ru.udmurtia.tb.service.PdfService;

import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportController {

    private final CaseRecordRepository caseRecordRepository;
    private final CaseRecordService caseRecordService;
    private final AppUserRepository appUserRepository;
    private final PdfService pdfService;
    private final DocxService docxService;
    private final AuditService auditService;

    public ReportController(CaseRecordRepository caseRecordRepository, CaseRecordService caseRecordService, AppUserRepository appUserRepository, PdfService pdfService, DocxService docxService, AuditService auditService) {
        this.caseRecordRepository = caseRecordRepository;
        this.caseRecordService = caseRecordService;
        this.appUserRepository = appUserRepository;
        this.pdfService = pdfService;
        this.docxService = docxService;
        this.auditService = auditService;
    }

    @GetMapping
    public String listReports(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        AppUser currentUser = appUserRepository.findByUsername(userDetails.getUsername());

        // Теперь ВСЕ видят ВСЕ отчеты (как вы и просили)
        List<CaseRecord> reports = caseRecordRepository.findAll();

        model.addAttribute("reports", reports);
        model.addAttribute("currentUser", currentUser); // Передаем текущего юзера для проверки в HTML
        return "reports/list";
    }

    @GetMapping("/new")
    public String showCreateForm(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        AppUser currentUser = appUserRepository.findByUsername(userDetails.getUsername());

        CaseRecordFormDto form = new CaseRecordFormDto();
        form.setReportDate(java.time.LocalDate.now());
        model.addAttribute("form", form);

        // ДОБАВЛЯЕМ РАЙОН:
        model.addAttribute("districtName", currentUser.getDistrict() != null ? currentUser.getDistrict().getName() : "Район не назначен");
        return "reports/form";
    }

    @PostMapping("/new")
    public String createReport(@ModelAttribute("form") CaseRecordFormDto form,
                               @AuthenticationPrincipal UserDetails userDetails,
                               Model model) {

        AppUser currentUser = appUserRepository.findByUsername(userDetails.getUsername());
        if (form.getReportDate() == null) {
            model.addAttribute("errors", List.of("Ошибка: Укажите дату отчета."));
            model.addAttribute("warnings", List.of()); // Чтобы не было ошибки на странице
            return "reports/form";
        }
        if (currentUser.getDistrict() == null) {
            model.addAttribute("errors", List.of("Ошибка: У вашей учетной записи не привязан район."));
            return "reports/form";
        }

        CaseRecord record = new CaseRecord();
        record.setReportDate(form.getReportDate());
        record.setTotalOnDu(form.getTotalOnDu());
        record.setNewCases(form.getNewCases());
        record.setContactsCount(form.getContactsCount());
        record.setGduI(form.getGduI());
        record.setGduIIa(form.getGduIIa());
        record.setGduIIb(form.getGduIIb());
        record.setGduIII(form.getGduIII());

        record.setAmbVideo(form.getAmbVideo());
        record.setInterrupted(form.getInterrupted());

        // Амбулаторно
        record.setAmbLchLong(form.getAmbLchLong());
        record.setAmbLchShort(form.getAmbLchShort());
        record.setAmbMluLong(form.getAmbMluLong());
        record.setAmbMluShort6m(form.getAmbMluShort6m());
        record.setAmbMluShort9m(form.getAmbMluShort9m());
        record.setAmbPreshluLong(form.getAmbPreshluLong());
        record.setAmbPreshluShort6m(form.getAmbPreshluShort6m());
        record.setAmbPreshluShort9m(form.getAmbPreshluShort9m());
        record.setAmbShlu(form.getAmbShlu());

        // Стационар
        record.setStatLchLong(form.getStatLchLong());
        record.setStatLchShort(form.getStatLchShort());
        record.setStatMluLong(form.getStatMluLong());
        record.setStatMluShort6m(form.getStatMluShort6m());
        record.setStatMluShort9m(form.getStatMluShort9m());
        record.setStatPreshluLong(form.getStatPreshluLong());
        record.setStatPreshluShort6m(form.getStatPreshluShort6m());
        record.setStatPreshluShort9m(form.getStatPreshluShort9m());
        record.setStatShlu(form.getStatShlu());

        // Дневной
        record.setDayLchLong(form.getDayLchLong());
        record.setDayLchShort(form.getDayLchShort());
        record.setDayMluLong(form.getDayMluLong());
        record.setDayMluShort6m(form.getDayMluShort6m());
        record.setDayMluShort9m(form.getDayMluShort9m());
        record.setDayPreshluLong(form.getDayPreshluLong());
        record.setDayPreshluShort6m(form.getDayPreshluShort6m());
        record.setDayPreshluShort9m(form.getDayPreshluShort9m());
        record.setDayShlu(form.getDayShlu());

        // Видео
        record.setVideoLchLong(form.getVideoLchLong());
        record.setVideoLchShort(form.getVideoLchShort());
        record.setVideoMluLong(form.getVideoMluLong());
        record.setVideoMluShort6m(form.getVideoMluShort6m());
        record.setVideoMluShort9m(form.getVideoMluShort9m());
        record.setVideoPreshluLong(form.getVideoPreshluLong());
        record.setVideoPreshluShort6m(form.getVideoPreshluShort6m());
        record.setVideoPreshluShort9m(form.getVideoPreshluShort9m());
        record.setVideoShlu(form.getVideoShlu());

        // САМИ СЧИТАЕМ ИТОГИ НА СЕРВЕРЕ (защита от сбоев JS)
        int realAmbTotal = record.getAmbLchLong() + record.getAmbLchShort() + record.getAmbMluLong() + record.getAmbMluShort6m() + record.getAmbMluShort9m() + record.getAmbPreshluLong() + record.getAmbPreshluShort6m() + record.getAmbPreshluShort9m() + record.getAmbShlu();
        record.setAmbTotal(realAmbTotal);

        int realStatTotal = record.getStatLchLong() + record.getStatLchShort() + record.getStatMluLong() + record.getStatMluShort6m() + record.getStatMluShort9m() + record.getStatPreshluLong() + record.getStatPreshluShort6m() + record.getStatPreshluShort9m() + record.getStatShlu();
        record.setStatTotal(realStatTotal);

        int realDayTotal = record.getDayLchLong() + record.getDayLchShort() + record.getDayMluLong() + record.getDayMluShort6m() + record.getDayMluShort9m() + record.getDayPreshluLong() + record.getDayPreshluShort6m() + record.getDayPreshluShort9m() + record.getDayShlu();
        record.setDayTotal(realDayTotal);

        record.setDoctor(currentUser);
        record.setDistrict(currentUser.getDistrict());

        ValidationResult validation = caseRecordService.validate(record);

        if (validation.hasErrors()) {
            model.addAttribute("errors", validation.errors());
            model.addAttribute("warnings", validation.warnings());
            return "reports/form";
        }

        caseRecordService.save(record);
        // ЛОГИРУЕМ СОЗДАНИЕ
        auditService.log(userDetails.getUsername(), "CREATE", "Отчет", record.getId(), "Создан отчет за " + record.getReportDate());
        return "redirect:/reports?success";
    }

    @GetMapping("/{id}")
    public String viewReport(@PathVariable("id") Long id,
                             @AuthenticationPrincipal UserDetails userDetails,
                             Model model) {
        // Ищем отчет в базе по ID
        CaseRecord report = caseRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Неверный ID отчета: " + id));

        // (В будущем здесь мы добавим проверку, что врач смотрит только свой отчет)

        model.addAttribute("report", report);
        return "reports/view";
    }

    // Этот метод спасает от ошибки 400 Bad Request, если врач оставил поле пустым
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(Integer.class, new java.beans.PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.trim().isEmpty()) {
                    setValue(0);
                } else {
                    try {
                        setValue(Integer.parseInt(text.trim()));
                    } catch (NumberFormatException e) {
                        setValue(0);
                    }
                }
            }
        });
        binder.registerCustomEditor(int.class, new java.beans.PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.trim().isEmpty()) {
                    setValue(0);
                } else {
                    try {
                        setValue(Integer.parseInt(text.trim()));
                    } catch (NumberFormatException e) {
                        setValue(0);
                    }
                }
            }
        });
    }

    @PostMapping("/{id}/delete")
    public String deleteReport(@PathVariable("id") Long id,
                               @AuthenticationPrincipal UserDetails userDetails) {

        CaseRecord report = caseRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Отчет не найден"));

        AppUser currentUser = appUserRepository.findByUsername(userDetails.getUsername());

        // Если это НЕ админ И отчет принадлежит НЕ этому врачу — запрещаем удаление
        if (!currentUser.getRole().equals("ADMIN") &&
                !report.getDoctor().getId().equals(currentUser.getId())) {
            throw new org.springframework.security.access.AccessDeniedException("Вы можете удалять только свои отчеты!");
        }

        // ЛОГИРУЕМ УДАЛЕНИЕ (сначала получаем инфу, пока запись не удалена)
        auditService.log(userDetails.getUsername(), "DELETE", "Отчет", id, "Удален отчет за " + report.getReportDate());
        caseRecordRepository.deleteById(id);
        return "redirect:/reports";
    }

    @GetMapping("/{id}/pdf")
    public org.springframework.http.ResponseEntity<byte[]> downloadPdf(@PathVariable("id") Long id) {
        CaseRecord report = caseRecordRepository.findById(id).orElseThrow();
        byte[] pdf = pdfService.generatePdf(report);

        return org.springframework.http.ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=report_" + id + ".pdf")
                .contentType(org.springframework.http.MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/{id}/docx")
    public org.springframework.http.ResponseEntity<byte[]> downloadDocx(@PathVariable("id") Long id) {
        CaseRecord report = caseRecordRepository.findById(id).orElseThrow();
        byte[] docx = docxService.generateDocx(report);

        return org.springframework.http.ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=report_" + id + ".docx")
                .contentType(org.springframework.http.MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.wordprocessingml.document"))
                .body(docx);
    }
}