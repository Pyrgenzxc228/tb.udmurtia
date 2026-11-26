package ru.udmurtia.tb.service;

import org.springframework.stereotype.Service;
import ru.udmurtia.tb.dto.ValidationResult;
import ru.udmurtia.tb.model.CaseRecord;
import ru.udmurtia.tb.repository.CaseRecordRepository;

@Service
public class CaseRecordService {

    private final CaseRecordRepository repository;
    private final ValidationService validationService;

    public CaseRecordService(CaseRecordRepository repository, ValidationService validationService) {
        this.repository = repository;
        this.validationService = validationService;
    }

    public ValidationResult validate(CaseRecord record) {
        return validationService.validate(record);
    }

    public CaseRecord save(CaseRecord record) {
        // В будущем здесь можно добавить проверку, что врач сохраняет только свой район
        return repository.save(record);
    }
}