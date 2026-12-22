package ru.udmurtia.tb.validation;

import org.springframework.stereotype.Component;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;

@Component
public class NoNegativeRule implements ValidationRule {
    @Override
    public void validate(CaseRecord record, ValidationResult result) {
        // Общие поля
        if (record.getTotalOnDu() < 0) result.addError("Ошибка: 'Всего на ДУ' не может быть отрицательным");
        if (record.getNewCases() < 0) result.addError("Ошибка: 'Вновь выявлено' не может быть отрицательным");
        if (record.getContactsCount() < 0) result.addError("Ошибка: 'Контактных' не может быть отрицательным");
        if (record.getGduI() < 0) result.addError("Ошибка: 'Группа I' не может быть отрицательной");
        if (record.getGduIIa() < 0) result.addError("Ошибка: 'Группа IIA' не может быть отрицательной");
        if (record.getGduIIb() < 0) result.addError("Ошибка: 'Группа IIБ' не может быть отрицательной");
        if (record.getGduIII() < 0) result.addError("Ошибка: 'Группа III' не может быть отрицательной");

        if (record.getAmbVideo() < 0) result.addError("Ошибка: 'Амбулаторно на видеоконтроле' не может быть отрицательным");
        if (record.getInterrupted() < 0) result.addError("Ошибка: 'Прервали лечение' не может быть отрицательным");

        // Проверяем ВСЕ режимы ХТ (Амбулаторно)
        if (record.getAmbLchLong() < 0 || record.getAmbLchShort() < 0 || record.getAmbMluLong() < 0 ||
                record.getAmbMluShort6m() < 0 || record.getAmbMluShort9m() < 0 || record.getAmbPreshluLong() < 0 ||
                record.getAmbPreshluShort6m() < 0 || record.getAmbPreshluShort9m() < 0 || record.getAmbShlu() < 0) {
            result.addError("Ошибка: В разделе 'Амбулаторно' есть отрицательные значения. Проверьте все поля.");
        }

        // Стационар
        if (record.getStatLchLong() < 0 || record.getStatLchShort() < 0 || record.getStatMluLong() < 0 ||
                record.getStatMluShort6m() < 0 || record.getStatMluShort9m() < 0 || record.getStatPreshluLong() < 0 ||
                record.getStatPreshluShort6m() < 0 || record.getStatPreshluShort9m() < 0 || record.getStatShlu() < 0) {
            result.addError("Ошибка: В разделе 'Стационар' есть отрицательные значения. Проверьте все поля.");
        }

        // Дневной
        if (record.getDayLchLong() < 0 || record.getDayLchShort() < 0 || record.getDayMluLong() < 0 ||
                record.getDayMluShort6m() < 0 || record.getDayMluShort9m() < 0 || record.getDayPreshluLong() < 0 ||
                record.getDayPreshluShort6m() < 0 || record.getDayPreshluShort9m() < 0 || record.getDayShlu() < 0) {
            result.addError("Ошибка: В разделе 'Дневной стационар' есть отрицательные значения. Проверьте все поля.");
        }

        // Видео
        if (record.getVideoLchLong() < 0 || record.getVideoLchShort() < 0 || record.getVideoMluLong() < 0 ||
                record.getVideoMluShort6m() < 0 || record.getVideoMluShort9m() < 0 || record.getVideoPreshluLong() < 0 ||
                record.getVideoPreshluShort6m() < 0 || record.getVideoPreshluShort9m() < 0 || record.getVideoShlu() < 0) {
            result.addError("Ошибка: В разделе 'Видеоконтроль' есть отрицательные значения. Проверьте все поля.");
        }
    }
}