package com.carfaxapp.controller;


import com.carfaxapp.dto.CarReportResponse;
import com.carfaxapp.service.VinCodeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@AllArgsConstructor
@RestController
public class ReportController {
    public VinCodeService vinCodeService;

    @GetMapping("/report/{vin}")
    public Mono<CarReportResponse> generateReport(@PathVariable String vin) {
        if(!vinCodeService.validateVinCode(vin)) {
            throw new IllegalArgumentException("Invalid vin");
        }
        return vinCodeService.decodeVin(vin);
    }
}
