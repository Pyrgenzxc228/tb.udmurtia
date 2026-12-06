package ru.udmurtia.tb.validation;

import org.springframework.stereotype.Component;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;

@Component
public class TreatmentExcessRule implements ValidationRule {
    @Override
    public void validate(CaseRecord record, ValidationResult result) {
        int videoTotal = record.getVideoLchLong() + record.getVideoLchShort() + record.getVideoMluLong() +
                record.getVideoMluShort6m() + record.getVideoMluShort9m() +
                record.getVideoPreshluLong() + record.getVideoPreshluShort6m() + record.getVideoPreshluShort9m() +
                record.getVideoShlu();

        int totalOnTreatment = record.getAmbTotal() + record.getStatTotal() + record.getDayTotal() + videoTotal;

        if (totalOnTreatment > record.getGduI()) {
            result.addError("Ошибка: Пациентов на лечении (" + totalOnTreatment +
                    ") больше, чем объявлено в 'Группе I' (" + record.getGduI() + ")!");
        }
    }
}