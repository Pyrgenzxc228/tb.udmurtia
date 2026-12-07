package ru.udmurtia.tb.repository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.udmurtia.tb.model.AppUser;

import java.util.List;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    // Подгружаем район при поиске по логину
    @EntityGraph(attributePaths = {"district"})
    AppUser findByUsername(String username);

    // Подгружаем район для ВСЕХ пользователей (для админ-панели)
    @Override
    @EntityGraph(attributePaths = {"district"})
    List<AppUser> findAll();

}