package ru.udmurtia.tb.service;

import org.apache.poi.xwpf.usermodel.*;
import org.springframework.stereotype.Service;
import ru.udmurtia.tb.model.CaseRecord;

import java.io.ByteArrayOutputStream;

@Service
public class DocxService {

    public byte[] generateDocx(CaseRecord r) {
        try (XWPFDocument document = new XWPFDocument();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            // Заголовок
            XWPFParagraph title = document.createParagraph();
            title.setAlignment(ParagraphAlignment.CENTER);
            XWPFRun titleRun = title.createRun();
            titleRun.setText("Отчет по диспансерному учету");
            titleRun.setBold(true);
            titleRun.setFontSize(16);

            // Инфо
            XWPFParagraph info = document.createParagraph();
            info.createRun().setText("Дата: " + r.getReportDate() + " | Район: " + r.getDistrict().getName() + " | Врач: " + r.getDoctor().getFullName());

            // Таблица
            XWPFTable table = document.createTable(2, 6);
            table.setWidth("100%");

            // Заголовки таблицы
            String[] headers = {"Всего на ДУ", "Группа I", "Амбулаторно", "Стационар", "Дневной", "Не получают"};
            for (int i = 0; i < headers.length; i++) {
                XWPFTableCell cell = table.getRow(0).getCell(i);
                cell.setColor("d9d9d9"); // Серый фон
                XWPFParagraph p = cell.getParagraphs().get(0);
                XWPFRun run = p.createRun();
                run.setText(headers[i]);
                run.setBold(true);
            }

            // Данные
            int notTreated = r.getGduI() - (r.getAmbTotal() + r.getStatTotal() + r.getDayTotal());
            String[] values = {
                    String.valueOf(r.getTotalOnDu()),
                    String.valueOf(r.getGduI()),
                    String.valueOf(r.getAmbTotal()),
                    String.valueOf(r.getStatTotal()),
                    String.valueOf(r.getDayTotal()),
                    String.valueOf(Math.max(0, notTreated))
            };
            for (int i = 0; i < values.length; i++) {
                table.getRow(1).getCell(i).setText(values[i]);
            }

            document.write(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при генерации DOCX", e);
        }
    }
}