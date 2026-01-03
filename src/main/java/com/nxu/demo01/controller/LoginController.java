package com.nxu.demo01.controller;

import com.nxu.demo01.dto.LoginForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/loginCheck")
    public String loginCheck(@Valid LoginForm loginForm, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "login";
        }

        boolean success = loginForm.getUsername().equals(loginForm.getPassword());
        model.addAttribute("success", success);
        model.addAttribute("username", loginForm.getUsername());
        return "loginResult";
    }
}
