package com.carfaxapp.service;

import org.springframework.stereotype.Service;

@Service
public class VinCodeService {
    public boolean validateVinCode(String vin) {
        return vin.matches("^[A-HJ-NPR-Z0-9]{17}$");
    }
}
