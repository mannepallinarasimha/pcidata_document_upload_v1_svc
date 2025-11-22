package com.wu.onep.dms.pcidata.upload.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class HealthChecker {

    @GetMapping(name="/")
    public void healthCheck(){
        log.info("health checker.");
    }
}
