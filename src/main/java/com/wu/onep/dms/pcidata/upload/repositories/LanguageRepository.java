package com.wu.onep.dms.pcidata.upload.repositories;

import com.wu.onep.dms.pcidata.upload.models.Country;
import com.wu.onep.dms.pcidata.upload.models.Language;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language, Integer> {

    @Cacheable(value = "Language", key="{#languageCode}", unless = "#result==null")
    Optional<Language> findByLanguageCode(String languageCode);
}
