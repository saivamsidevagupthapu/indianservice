package com.Indianspringbootproject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Indianspringbootproject.Entity.VehicleInfo;

public interface VehicleRepository extends JpaRepository<VehicleInfo, Long> {

	VehicleInfo findByVehicleNumber(String vehicleNumber);
}
