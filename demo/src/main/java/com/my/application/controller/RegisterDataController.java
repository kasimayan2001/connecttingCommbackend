
package com.my.application.controller;

import com.my.application.model.RegisterDataDTO;
import com.my.application.service.RegisterDataService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class RegisterDataController {

    @Autowired
    private RegisterDataService registerDataService;

    // SAVE REGISTER DATA
    @PostMapping("/saveregisterdata")
    public String postRegisterdata(
            @RequestBody RegisterDataDTO registerDataDTO) {

        return registerDataService.saveRegisterData(registerDataDTO);
    }

    // GET PROFILE DATA
    @GetMapping("/getProfile/{username}")
    public Object getProfile(
            @PathVariable String username) {

        return registerDataService.getProfile(username);
    }

    // UPDATE PROFILE DATA
    @PutMapping("/updateProfile/{username}")
    public String updateProfile(
            @PathVariable String username,
            @RequestBody RegisterDataDTO registerDataDTO) {

        return registerDataService.updateProfile(
                username, registerDataDTO);
    }

    // FORGOT PASSWORD
    @PutMapping("/forgotPassword")
    public String forgotPassword(
            @RequestParam String username,
            @RequestParam String emailId,
            @RequestParam String newPassword,
            @RequestParam String confirmPassword) {

        return registerDataService.forgotPassword(
                username,
                emailId,
                newPassword,
                confirmPassword);
    }
}
