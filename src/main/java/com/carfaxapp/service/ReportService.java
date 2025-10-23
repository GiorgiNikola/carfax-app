package com.carfaxapp.service;

import com.carfaxapp.dto.CarReportResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ReportService {


    public CarReportResponse generateReport(String vin) {
        return new CarReportResponse()
                .setVin(vin)
                .setMake("Make")
                .setModel("Model")
                .setYear(2005)
                .setAccidents(5)
                .setOwners(2)
                .setRecalls(List.of("Airbag inflator issue"))
                .setServiceRecords(List.of("Oil change - 2023-03-10"));
    }
}
