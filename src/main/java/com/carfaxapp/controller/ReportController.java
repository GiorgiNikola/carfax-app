package com.carfaxapp.controller;


import com.carfaxapp.dto.CarReportResponse;
import com.carfaxapp.service.ReportService;
import com.carfaxapp.service.VinCodeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class ReportController {
    public VinCodeService vinCodeService;
    public ReportService reportService;

    @GetMapping("/report/{vin}")
    public CarReportResponse generateReport(@PathVariable String vin) {
        if(vinCodeService.validateVinCode(vin)) {
            return reportService.generateReport(vin);
        } else {
            throw new IllegalArgumentException("Invalid vin");
        }
    }
}
