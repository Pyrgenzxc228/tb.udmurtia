package ru.udmurtia.tb.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import ru.udmurtia.tb.model.CaseRecord;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    private final TemplateEngine templateEngine;

    public PdfService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdf(CaseRecord report) {
        // Готовим данные для HTML-шаблона
        Context context = new Context();
        context.setVariable("report", report);

        // Рендерим HTML (шаблон создадим ниже)
        String html = templateEngine.process("reports/pdf-report", context);

        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();

            builder.useFont(() -> {
                try {
                    return new org.springframework.core.io.ClassPathResource("fonts/arial.ttf").getInputStream();
                } catch (Exception e) {
                    throw new RuntimeException("Шрифт не найден! Проверьте папку resources/fonts/", e);
                }
            }, "Arial");

            builder.withHtmlContent(html, "/");
            builder.toStream(os);
            builder.run();
            return os.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при генерации PDF", e);
        }
    }
}