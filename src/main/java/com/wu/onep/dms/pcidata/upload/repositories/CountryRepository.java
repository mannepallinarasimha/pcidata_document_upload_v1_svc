package com.wu.onep.dms.pcidata.upload.repositories;

import com.wu.onep.dms.pcidata.upload.models.Country;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountryRepository extends JpaRepository<Country, String> {

    @Cacheable(value = "country", key="#countryCode", unless = "#result==null")
    Optional<Country> findByCountryCode(String countryCode);
}
