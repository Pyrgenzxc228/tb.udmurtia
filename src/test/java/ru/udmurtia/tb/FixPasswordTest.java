package ru.udmurtia.tb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.repository.AppUserRepository;

@SpringBootTest
public class FixPasswordTest {

    @Autowired
    private AppUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void fixDoctorPassword() {
        AppUser doctor = userRepository.findByUsername("doctor");
        if (doctor != null) {
            // Шифруем слово "doctor" и сохраняем в базу
            doctor.setPasswordHash(passwordEncoder.encode("doctor"));
            userRepository.save(doctor);
            System.out.println("==================================================");
            System.out.println("ПАРОЛЬ ДЛЯ ВРАЧА УСПЕШНО ИЗМЕНЕН НА: doctor");
            System.out.println("==================================================");
        } else {
            System.out.println("Пользователь doctor не найден!");
        }
    }
}