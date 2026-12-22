package ru.udmurtia.tb.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.model.CaseRecord;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CaseRecordRepository extends JpaRepository<CaseRecord, Long> {

    List<CaseRecord> findByReportDate(LocalDate reportDate);

    // @EntityGraph заставляет Hibernate подгрузить район и врача СРАЗУ
    @EntityGraph(attributePaths = {"district", "doctor"})
    List<CaseRecord> findByDoctor(AppUser doctor);

    // И для админа тоже сразу подгружаем связи
    @Override
    @EntityGraph(attributePaths = {"district", "doctor"})
    List<CaseRecord> findAll();

    @Override
    @EntityGraph(attributePaths = {"district", "doctor"})
    Optional<CaseRecord> findById(Long id);
}