package com.carfaxapp.controller;


import com.carfaxapp.service.VinCodeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class ReportController {
    public VinCodeService vinCodeService;

    @GetMapping("/report/{vin}")
    public String generateReport(@PathVariable String vin) {
        if(vinCodeService.validateVinCode(vin)) {
            return "Your report is generated!" + " vin: " + vin;
        } else {
            return "Your vin code is not valid";
        }
    }
}
