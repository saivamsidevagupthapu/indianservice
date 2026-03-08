package com.stablespringbootproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.stablespringbootproject.Dto.Stablerequest;
import com.stablespringbootproject.Dto.Stableresponse;
import com.stablespringbootproject.Service.Stableservice;

@RestController
@RequestMapping("/stable")
public class Stablecontroller {

    @Autowired
    private Stableservice stableService;

    // POST API
    @PostMapping("/vehicle")
    public Stableresponse getVehicleDetails(@RequestBody Stablerequest request) {

        return stableService.fetchVehicle(request);
    }

    // GET API
    @GetMapping("/vehicle/{country}/{vehicleNumber}")
    public Stableresponse getVehicleDetailsByGet(
            @PathVariable String country,
            @PathVariable String vehicleNumber) {

        Stablerequest request = new Stablerequest();
        request.setCountry(country);
        request.setVehicleno(vehicleNumber);

        return stableService.fetchVehicle(request);
    }
}