package ru.udmurtia.tb.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.repository.AppUserRepository;

@Controller
public class AuthController {

    private final AppUserRepository appUserRepository;

    public AuthController(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/")
    public String homePage(Authentication auth, Model model) {
        if (auth != null) {
            AppUser user = appUserRepository.findByUsername(auth.getName());
            model.addAttribute("username", auth.getName());

            // Передаем район в модель (если он есть)
            if (user != null && user.getDistrict() != null) {
                model.addAttribute("districtName", user.getDistrict().getName());
            } else {
                model.addAttribute("districtName", "Все районы (Админ)");
            }
        }
        return "home";
    }
}