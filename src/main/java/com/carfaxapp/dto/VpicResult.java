package com.carfaxapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class VpicResult {
    @JsonProperty("Variable")
    private String variable;

    @JsonProperty("Value")
    private String value;
}
