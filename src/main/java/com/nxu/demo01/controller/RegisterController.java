package com.nxu.demo01.controller;

import com.nxu.demo01.dto.RegisterForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class RegisterController {

    private static final List<String> PROVINCES = List.of("宁夏", "陕西", "甘肃", "其他");
    private static final List<String> HOBBIES = List.of("唱歌", "跳舞", "篮球", "说唱");

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        model.addAttribute("provinces", PROVINCES);
        model.addAttribute("hobbies", HOBBIES);
        return "register";
    }

    @PostMapping("/doRegister")
    public String doRegister(@Valid RegisterForm registerForm, BindingResult bindingResult, Model model) {
        model.addAttribute("provinces", PROVINCES);
        model.addAttribute("hobbies", HOBBIES);

        if (bindingResult.hasErrors()) {
            return "register";
        }

        model.addAttribute("form", registerForm);
        return "registerResult";
    }
}
