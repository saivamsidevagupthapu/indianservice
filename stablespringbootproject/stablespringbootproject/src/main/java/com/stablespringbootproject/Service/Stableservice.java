package com.stablespringbootproject.Service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import com.stablespringbootproject.Dto.Stablerequest;
import com.stablespringbootproject.Dto.Stableresponse;
import com.stablespringbootproject.Entity.Countryentity;
import com.stablespringbootproject.Entity.Countryserviceentity;
import com.stablespringbootproject.Entity.VendorJsonMapping;
import com.stablespringbootproject.Entity.Vendorapi;
import com.stablespringbootproject.Entity.Vendorentity;
import com.stablespringbootproject.repository.Countryrepo;
import com.stablespringbootproject.repository.Countryservicerepo;
import com.stablespringbootproject.repository.VendorJsonMappingrepo;
import com.stablespringbootproject.repository.Vendorapirepo;
import com.stablespringbootproject.repository.Vendorrepo;

@Service
public class Stableservice {

    private final RestTemplate restTemplate;
    private final Countryrepo countryRepo;
    private final Countryservicerepo stableRepo;
    private final Vendorrepo vendorRepo;
    private final Vendorapirepo vendorApiRepository;
    private final VendorJsonMappingrepo jsonMappingRepo;

    public Stableservice(RestTemplate restTemplate,
                         Countryrepo countryRepo,
                         Countryservicerepo stableRepo,
                         Vendorrepo vendorRepo,
                         Vendorapirepo vendorApiRepository,
                         VendorJsonMappingrepo jsonMappingRepo) {

        this.restTemplate = restTemplate;
        this.countryRepo = countryRepo;
        this.stableRepo = stableRepo;
        this.vendorRepo = vendorRepo;
        this.vendorApiRepository = vendorApiRepository;
        this.jsonMappingRepo = jsonMappingRepo;
    }

    public Stableresponse fetchVehicle(Stablerequest request) {

        // 1️⃣ COUNTRY TABLE
        Countryentity country =
                countryRepo.findByCountryCode(request.getCountry())
                .orElseThrow(() -> new RuntimeException("Country Not Found"));

        // 2️⃣ COUNTRY SERVICE REGISTRY (ONLY ACTIVE SERVICES)
        List<Countryserviceentity> services =
                stableRepo.findByActiveTrue();

        for (Countryserviceentity service : services) {

            if (service.getCountryCode().equalsIgnoreCase(country.getCountryCode())) {

                try {

                    // 3️⃣ VENDOR TABLE (NO ACTIVE CHECK)
                    Vendorentity vendor =
                            vendorRepo.findByVendorName(request.getVendorname());

                    if (vendor == null) {
                        throw new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "No Vendor Found"
                        );
                    }          // 4️⃣ VENDOR API TABLE
                    List<Vendorapi> vendorApis =
                            vendorApiRepository.findApisByVendorName(vendor.getVendorName());
                   

                    for (Vendorapi vendorApi : vendorApis) {

                        String vendorPath = vendorApi.getApiUrl();

                        // Build API URL
                        String url = service.getBaseUrl()
                                + vendorPath
                                + "/"
                                + request.getVehicleno();

                        System.out.println("Calling URL : " + url);

                        // Call Vendor API
                        Map<String, Object> vendorResponse =
                                restTemplate.getForObject(url, Map.class);
                        System.out.println("The response is"+vendorResponse);
                        if (vendorResponse != null) {

                            // 5️⃣ JSON MAPPING TABLE
                            List<VendorJsonMapping> mappings =
                                    jsonMappingRepo.findByApiId(vendorApi.getApiId());

                            Stableresponse response = new Stableresponse();

                            for (VendorJsonMapping mapping : mappings) {

                                Object vehicleNo =
                                        vendorResponse.get(mapping.getVehiclenumber());

                                Object make =
                                        vendorResponse.get(mapping.getMake());

                                Object model =
                                        vendorResponse.get(mapping.getModel());

                                Object year =
                                        vendorResponse.get(mapping.getYear());

                                if (vehicleNo != null)
                                    response.setVehiclenumber(vehicleNo.toString());

                                if (make != null)
                                    response.setMake(make.toString());

                                if (model != null)
                                    response.setModel(model.toString());

                                if (year != null)
                                    response.setYear(year.toString());
                            }

                            response.setCountry(service.getCountryCode());

                            return response;
                        }
                    }

                } catch (Exception e) {

                    System.out.println("Service failed for country : "
                            + service.getCountryCode());
                    throw e;
                }
            }
        }

     throw new RuntimeException("vehicle not found"); 
    }
}