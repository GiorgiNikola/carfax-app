package com.carfaxapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {
    @GetMapping("/report")
    public String report() {
        return "Your report is generated!";
    }
}
