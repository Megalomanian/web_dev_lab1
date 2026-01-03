package com.nxu.demo01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class TodayController {

    @GetMapping("/today")
    public Map<String, Object> today() {
        LocalDateTime now = LocalDateTime.now();
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("year", now.getYear());
        m.put("month", now.getMonthValue());
        m.put("day", now.getDayOfMonth());
        m.put("hour", now.getHour());
        m.put("minute", now.getMinute());
        m.put("weekday", now.getDayOfWeek().toString());
        return m;
    }
}
