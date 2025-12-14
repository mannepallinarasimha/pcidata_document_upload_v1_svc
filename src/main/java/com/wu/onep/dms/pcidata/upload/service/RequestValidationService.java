package com.wu.onep.dms.pcidata.upload.service;

public interface RequestValidationService {
    Boolean validateCredentials(String username, String password);
}
