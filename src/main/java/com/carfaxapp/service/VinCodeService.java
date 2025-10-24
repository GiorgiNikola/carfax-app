package com.carfaxapp.service;

import com.carfaxapp.dto.CarReportResponse;
import com.carfaxapp.dto.VpicResponse;
import com.carfaxapp.dto.VpicResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.logging.Logger;

@Slf4j
@Service
public class VinCodeService {

    private final WebClient webClient;

    public VinCodeService(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://vpic.nhtsa.dot.gov/api/vehicles").build();
    }

    public boolean validateVinCode(String vin) {
        return vin.matches("^[A-HJ-NPR-Z0-9]{17}$");
    }

    public Mono<CarReportResponse> decodeVin(String vin) {
        return webClient
                .get()
                .uri("/DecodeVin/{vin}?format=json", vin)
                .retrieve()
                .bodyToMono(VpicResponse.class)
                .map(this::mapToCarReportResponse);
    }

    public CarReportResponse mapToCarReportResponse(VpicResponse response) {
        if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
            throw new IllegalArgumentException("No results found for this VIN");
        }

        CarReportResponse dto = new CarReportResponse();
        return dto
                .setVin(response.getVin().substring(4))
                .setMake(findValue(response, "Make"))
                .setModel(findValue(response, "Model"))
                .setYear(Integer.parseInt(findValue(response, "Model Year")))
                .setEngineCylinders(Integer.parseInt(findValue(response, "Engine Number of Cylinders")))
                .setTrim(findValue(response, "Trim"));
    }

    private String findValue(VpicResponse response, String variableName) {
        return response.getResults().stream()
                .filter(r -> variableName.equalsIgnoreCase(r.getVariable()))
                .map(VpicResult::getValue)
                .findFirst()
                .orElse(null);
    }
}
