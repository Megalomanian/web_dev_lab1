package com.nxu.demo01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(
            @RequestParam(required = false, defaultValue = "无名氏") String username,
            @RequestParam(required = false, defaultValue = "1") Integer gender
    ) {
        String title = (gender != null && gender == 0) ? "女士" : "先生";
        return "你好，" + username + title;
    }
}
