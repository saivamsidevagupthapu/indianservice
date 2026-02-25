package com.vehicle.stable_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StableService {

    @Autowired
    private RestTemplate restTemplate;

    public Object fetchVehicleDetails(String vNum, String country) {

        if (vNum == null || vNum.isBlank()) {
            throw new RuntimeException("vehicleNumber is required");
        }

        if (country == null || country.isBlank()) {
            throw new RuntimeException("country is required");
        }

        String targetUrl;

        if ("USA".equalsIgnoreCase(country)) {
            targetUrl =
                "http://USA-API/api/USA/vehicledetails?vhNo=" + vNum;

        } else if ("IN".equalsIgnoreCase(country)
                || "INDIA".equalsIgnoreCase(country)) {

            targetUrl =
                "http://india-service/vehicle/" + vNum;

        } else {
            throw new RuntimeException(
                "Unsupported country. Only USA and IN are supported."
            );
        }

        Object data;

        try {
            data = restTemplate.getForObject(targetUrl, Object.class);
        } catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {
            data = "Vehicle not found.";
        }

        return data;
    }
}