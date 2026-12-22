package ru.udmurtia.tb.validation;

import org.springframework.stereotype.Component;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;

@Component
public class RegimensSumRule implements ValidationRule {
    @Override
    public void validate(CaseRecord record, ValidationResult result) {
        // Проверяем, что если есть амбулаторные больные, то расписаны и режимы
        int sumAmbRegimens = record.getAmbLchLong() + record.getAmbLchShort() +
                record.getAmbMluLong() + record.getAmbMluShort6m() + record.getAmbMluShort9m() +
                record.getAmbPreshluLong() + record.getAmbPreshluShort6m() + record.getAmbPreshluShort9m() +
                record.getAmbShlu();

        if (record.getAmbTotal() > 0 && sumAmbRegimens == 0) {
            result.addWarning("Указано амбулаторное лечение, но не расписаны режимы ХТ (ЛЧ, МЛУ и т.д.)");
        }
    }
}