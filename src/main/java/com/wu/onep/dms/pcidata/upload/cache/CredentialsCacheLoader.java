package com.wu.onep.dms.pcidata.upload.cache;

import com.wu.onep.dms.pcidata.upload.models.UserDetails;
import com.wu.onep.dms.pcidata.upload.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@AllArgsConstructor
@Component
public class CredentialsCacheLoader {
    private final UserRepository userRepository;
    public static Map<String, String> credentialsCache = new HashMap<>();
    @PostConstruct
    public void onLoadStartUp(){
        log.info("start loading onload start up method");
        List<UserDetails> allDBUsers = userRepository.findAll();
        if(!allDBUsers.isEmpty()){
            for(UserDetails user : allDBUsers){
                credentialsCache.put(user.getUsername(), user.getPassword());
            }
        }
        log.info("credentialsCache : {}", credentialsCache);
        log.info("end onload start up.");
    }
}
