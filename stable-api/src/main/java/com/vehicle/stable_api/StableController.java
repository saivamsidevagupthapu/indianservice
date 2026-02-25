package com.vehicle.stable_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class StableController {

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/getvehicleinfo")
    public VehicleResponse getvehicleinfo(@RequestBody Map<String, String> request) {

        System.out.println("REQUEST BODY = " + request);

        String vNum = request.get("vehicleNumber");
        String country = request.get("country");

        if (vNum == null || vNum.isBlank()) {
            throw new RuntimeException("vehicleNumber is required");
        }

        if (country == null || country.isBlank()) {
            throw new RuntimeException("country is required");
        }

        String targetUrl;

        if ("USA".equalsIgnoreCase(country)) {
            // Eureka service name
            targetUrl = "http://USA-API/api/USA/vehicledetails?vhNo=" + vNum;

        } else if ("IN".equalsIgnoreCase(country) || "INDIA".equalsIgnoreCase(country)) {
            // Eureka service name
            targetUrl = "http://india-service/vehicle/" + vNum;

        } else {
            throw new RuntimeException("Unsupported country. Only USA and IN are supported.");
        }

        Object data = restTemplate.getForObject(targetUrl, Object.class);

        if (data == null) {
            data = "Vehicle not found.";
        }

        return new VehicleResponse(vNum, country.toUpperCase(), data);
    }

    @GetMapping("/display")
    public VehicleResponse display(
            @RequestParam String vehicleNumber,
            @RequestParam String country) {

        String targetUrl;

        if ("USA".equalsIgnoreCase(country)) {
            targetUrl = "http://USA-API/api/USA/vehicledetails?vhNo=" + vehicleNumber;

        } else if ("IN".equalsIgnoreCase(country) || "INDIA".equalsIgnoreCase(country)) {
            targetUrl = "http://india-service/api/IN/vehicleinfo?vehiclenumber=" + vehicleNumber;

        } else {
            throw new RuntimeException("Unsupported country");
        }

        Object data = restTemplate.getForObject(targetUrl, Object.class);

        if (data == null) {
            data = "Vehicle not found.";
        }

        return new VehicleResponse(vehicleNumber, country.toUpperCase(), data);
    }
}
