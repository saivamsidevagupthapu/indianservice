
package com.stablespringbootproject.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vendorapi")
public class Vendorapi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long apiId;

    @Column(name = "vendor_id")
    private Long vendorId;

    @Column(name = "api_url")
    private String apiUrl;

    public Long getApiId() {
        return apiId;
    }

    public void setApiId(Long apiId) {
        this.apiId = apiId;
    }

    public Long getVendorId() {
        return vendorId;
    }

    public void setVendorId(Long vendorId) {
        this.vendorId = vendorId;
    }

    public String getApiUrl() {
        return apiUrl;
    }

    public void setApiUrl(String apiUrl) {
        this.apiUrl = apiUrl;
    }
}