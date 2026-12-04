package com.my.application.controller;

import com.my.application.service.RegisterDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginpasswordController {
    @Autowired
    private RegisterDataService registerDataService;
    @CrossOrigin(origins = "*")
    @GetMapping("/password/{username}")
    public String findpassword(@PathVariable String username){
        return registerDataService.getPasswordByUsername(username);
    }
}
