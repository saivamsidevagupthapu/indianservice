package com.stablespringbootproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;

import com.stablespringbootproject.Entity.Vendorapi;

public interface Vendorapirepo extends JpaRepository<Vendorapi, Integer> {

    @Query(value =
        "SELECT va.* FROM vendor_apis va " +
        "JOIN vendor v ON va.vendor_id = v.vendor_id " +
        "WHERE v.vendor_name = :vendorName",
        nativeQuery = true)
    List<Vendorapi> findApisByVendorName(@Param("vendorName") String vendorName);
}