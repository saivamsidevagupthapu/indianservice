package com.stablespringbootproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stablespringbootproject.Entity.VendorJsonMapping;

public interface VendorJsonMappingrepo extends JpaRepository<VendorJsonMapping, Long> {

    List<VendorJsonMapping> findByVendorId(Long vendorId);

    List<VendorJsonMapping> findByApiId(Long apiId);

    List<VendorJsonMapping> findByCountryId(Long countryId);
}