package ru.udmurtia.tb.validation;

import org.springframework.stereotype.Component;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;

@Component
public class GroupSumExcessRule implements ValidationRule {
    @Override
    public void validate(CaseRecord record, ValidationResult result) {
        // Считаем сумму всех 4 групп
        int sumGroups = record.getGduI() + record.getGduIIa() + record.getGduIIb() + record.getGduIII();

        // Проверяем, что сумма групп не больше, чем всего на ДУ
        if (sumGroups > record.getTotalOnDu()) {
            result.addError("Ошибка: Сумма всех групп ГДУ (" + sumGroups +
                    ") не может быть больше, чем 'Всего на ДУ' (" + record.getTotalOnDu() + ")!");
        }
    }
}