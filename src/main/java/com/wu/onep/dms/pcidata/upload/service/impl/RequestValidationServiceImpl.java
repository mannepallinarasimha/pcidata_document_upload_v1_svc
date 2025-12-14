package com.wu.onep.dms.pcidata.upload.service.impl;

import com.wu.onep.dms.pcidata.upload.cache.CredentialsCacheLoader;
import com.wu.onep.dms.pcidata.upload.models.UserDetails;
import com.wu.onep.dms.pcidata.upload.repositories.UserRepository;
import com.wu.onep.dms.pcidata.upload.service.RequestValidationService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
@AllArgsConstructor
public class RequestValidationServiceImpl implements RequestValidationService {
    private final CredentialsCacheLoader credentialsCacheLoader;
    private final UserRepository userRepository;
    /**
     * @param username
     * @param password
     * @return
     */
    @Override
    public Boolean validateCredentials(String username, String password) {
        Boolean isValidCredentials = false;
        Map<String, String> credentialsCache = credentialsCacheLoader.credentialsCache;
        for(Map.Entry map: credentialsCache.entrySet()){
            if(map.getKey().equals(username) && map.getValue().equals(password)){
                isValidCredentials = true;
            }
        }
        return isValidCredentials;
    }
}
