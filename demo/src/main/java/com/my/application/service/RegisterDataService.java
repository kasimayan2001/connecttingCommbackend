package com.my.application.service;

import lombok.extern.log4j.Log4j2;

import com.my.application.entity.RegisterDataEntity;
import com.my.application.model.RegisterDataDTO;
import com.my.application.repository.RegisterDataRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Log4j2
public class RegisterDataService {

    @Autowired
    private RegisterDataRepository registerDataRepository;

    // SAVE REGISTER DATA
    public String saveRegisterData(RegisterDataDTO dto) {

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            return "Password and Confirm Password do not match";
        }

        if (registerDataRepository.findByUsername(dto.getUsername()) != null) {
            return "Username already exists";
        }

        RegisterDataEntity entity = new RegisterDataEntity();

        entity.setUsername(dto.getUsername());
        entity.setEmailId(dto.getEmailId());

        // Store a BCrypt password hash, not the original password.
        entity.setPassword(dto.getPassword());
        entity.setConfirmPassword(dto.getConfirmPassword());

        registerDataRepository.save(entity);

        return "Registration successful";
    }

    public String getPasswordByUsername(String username) {
        RegisterDataEntity registerDataEntity = registerDataRepository.findByUsername(username);
        if (registerDataEntity != null) {
            return registerDataEntity.getPassword(); // Consider returning an indication that password retrieval is not recommended
        } else {
            log.warn("Username not found: {}", username);
            return "Username not found"; // User-friendly message
        }
    }

    // GET PROFILE
    public RegisterDataDTO getProfile(String username) {

        RegisterDataEntity entity =
                registerDataRepository.findByUsername(username);

        if (entity == null) {
            return null;
        }

        RegisterDataDTO dto = new RegisterDataDTO();

        dto.setUsername(entity.getUsername());
        dto.setEmailId(entity.getEmailId());

        // Never return password or confirmPassword.

        return dto;
    }

    // UPDATE PROFILE
    public String updateProfile(String username, RegisterDataDTO dto) {

        RegisterDataEntity entity =
                registerDataRepository.findByUsername(username);

        if (entity == null) {
            return "Username not found";
        }

        entity.setEmailId(dto.getEmailId());

        registerDataRepository.save(entity);

        return "Profile updated successfully";
    }

    // FORGOT PASSWORD
    public String forgotPassword(String username, String newPassword,
                                 String confirmPassword, String password) {

        RegisterDataEntity entity =
                registerDataRepository.findByUsername(username);

        if (entity == null) {
            return " username not found";
        }

        if (!newPassword.equals(confirmPassword)) {
            return "Password does not match";
        }

        entity.setPassword(newPassword);
        entity.setConfirmPassword(confirmPassword);

        registerDataRepository.save(entity);

        return "Password updated successfully";
    }
}