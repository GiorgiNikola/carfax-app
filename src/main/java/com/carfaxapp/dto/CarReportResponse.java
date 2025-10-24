package com.carfaxapp.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class CarReportResponse {
    private String vin;
    private String make;
    private String model;
    private int year;
    private String trim;
    private int engineCylinders;
}
