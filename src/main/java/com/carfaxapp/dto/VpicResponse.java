package com.carfaxapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class VpicResponse {
    @JsonProperty("Message")
    private String message;
    @JsonProperty("SearchCriteria")
    private String vin;
    @JsonProperty("Results")
    private List<VpicResult> results;
}
