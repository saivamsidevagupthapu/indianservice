package com.usaspringbootproject.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.usaspringbootproject.Entity.VehicleEntity;
import com.usaspringbootproject.Service.Vehicleservice;

@RestController
@RequestMapping("/usa")
public class VehicleController {

    private final Vehicleservice vehicleService;

    public VehicleController(Vehicleservice vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/vehicle/{vendorname}/{vehicleNumber}")
    public VehicleEntity getVehicle(@PathVariable String vehicleNumber,@PathVariable String vendorname) {
        return vehicleService.getVehicleByNumber(vehicleNumber, vendorname);
    }

    @GetMapping("/vehicles")
    public List<VehicleEntity> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @PostMapping("/vehicles")
    public VehicleEntity saveVehicle(@RequestBody VehicleEntity vehicle) {
        return vehicleService.saveVehicle(vehicle);
    }
}