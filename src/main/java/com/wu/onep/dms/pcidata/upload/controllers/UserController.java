package com.wu.onep.dms.pcidata.upload.controllers;

import com.wu.onep.dms.pcidata.upload.models.UserDetails;
import com.wu.onep.dms.pcidata.upload.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping(path="create-users")
    public ResponseEntity<List<UserDetails>> createUsers(@RequestBody List<UserDetails> users){
        return new ResponseEntity<>(userService.createUsers(users), HttpStatus.CREATED);
    }
}
