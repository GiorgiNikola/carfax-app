package com.carfaxapp.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class CarReportResponse {
    private String vin;
    private String make;
    private String model;
    private int year;
    private int accidents;
    private int owners;
    private List<String> recalls;
    private List<String> serviceRecords;
}
