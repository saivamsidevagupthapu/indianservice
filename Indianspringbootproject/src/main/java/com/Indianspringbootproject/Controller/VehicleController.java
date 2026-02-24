package com.Indianspringbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Indianspringbootproject.Entity.VehicleInfo;
import com.Indianspringbootproject.service.VehicleService;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {

	@Autowired
	private VehicleService service;

	@PostMapping("/vehicleinfo")
	public VehicleInfo createVehicle(@RequestBody VehicleInfo vehicle) {
		return service.saveVehicle(vehicle);
	}

	@GetMapping("/{vehicleNumber}")
	public VehicleInfo getVehicle(@PathVariable String vehicleNumber) {
		return service.getVehicleInfo(vehicleNumber);
	}
}
