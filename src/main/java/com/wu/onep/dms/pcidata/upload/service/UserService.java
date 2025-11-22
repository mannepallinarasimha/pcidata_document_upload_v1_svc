package com.wu.onep.dms.pcidata.upload.service;

import com.wu.onep.dms.pcidata.upload.models.UserDetails;

import java.net.URI;
import java.util.List;

public interface UserService {
    List<UserDetails> createUsers(List<UserDetails> users);
}
