package com.vehicle.stable_api;

public class VehicleResponse {
    public String vehicleNumber;
    public String country;
    public Object details;

    public VehicleResponse(String vehicleNumber, String country, Object details) {
        this.vehicleNumber = vehicleNumber;
        this.country = country;
        this.details = details;
    }
}