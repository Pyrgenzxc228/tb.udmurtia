package ru.udmurtia.tb.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.udmurtia.tb.dto.UserFormDto;
import ru.udmurtia.tb.model.AppUser;
import ru.udmurtia.tb.model.District;
import ru.udmurtia.tb.repository.AppUserRepository;
import ru.udmurtia.tb.repository.DistrictRepository;

import java.util.List;

@Controller
@RequestMapping("/admin/users")
public class AdminController {

    private final AppUserRepository userRepository;
    private final DistrictRepository districtRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminController(AppUserRepository userRepository, DistrictRepository districtRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.districtRepository = districtRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("form", new UserFormDto());
        model.addAttribute("districts", districtRepository.findAll());
        return "admin/user-form";
    }

    @PostMapping("/new")
    public String createUser(@ModelAttribute("form") UserFormDto form) {
        AppUser user = new AppUser();
        user.setUsername(form.getUsername());
        user.setFullName(form.getFullName());
        user.setPasswordHash(passwordEncoder.encode(form.getPassword()));
        user.setRole(form.getRole());

        if (form.getDistrictId() != null) {
            District district = districtRepository.findById(form.getDistrictId()).orElse(null);
            user.setDistrict(district);
        }

        userRepository.save(user);
        return "redirect:/admin/users?success";
    }
}