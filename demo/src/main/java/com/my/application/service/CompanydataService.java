
package com.my.application.service;

import com.my.application.entity.CompanydataEntity;
import com.my.application.model.CompanydataDTO;
import com.my.application.repository.CompanydataRepository;

import lombok.extern.log4j.Log4j2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class CompanydataService {

    @Autowired
    private CompanydataRepository companydataRepository;

    // SAVE COMPANY DATA
    public String savecompanydata(CompanydataDTO dto) {

        try {

            // Check whether company already exists
            if (companydataRepository.count() > 0) {
                return "Company data already exists. Please update.";
            }

            CompanydataEntity entity = new CompanydataEntity();

            entity.setCompanyname(dto.getCompanyname());
            entity.setGstNO(dto.getGstNO());
            entity.setPhonenumber(dto.getPhonenumber());
            entity.setAddress(dto.getAddress());
            entity.setAccountName(dto.getAccountName());
            entity.setAccountNumber(dto.getAccountNumber());
            entity.setIfscCode(dto.getIfscCode());

            companydataRepository.save(entity);

            return "Company data added successfully";

        } catch (Exception e) {

            log.error("Error saving company data", e);

            return "Company data save failed";
        }
    }

    // GET COMPANY DATA
    public List<CompanydataEntity> getComponydeteil() {

        try {

            return companydataRepository.findAll();

        } catch (Exception e) {

            log.error("Error fetching company data", e);

            throw new RuntimeException("Unable to get company details");
        }
    }

    // UPDATE COMPANY DATA
    public String updateCompanyData(CompanydataDTO dto) {

        try {

            // Get existing company record
            CompanydataEntity entity =
                    companydataRepository.findAll()
                            .stream()
                            .findFirst()
                            .orElse(null);

            if (entity == null) {
                return "Company data not found. Please save company details first.";
            }

            // Update existing company details
            entity.setCompanyname(dto.getCompanyname());
            entity.setGstNO(dto.getGstNO());
            entity.setPhonenumber(dto.getPhonenumber());
            entity.setAddress(dto.getAddress());
            entity.setAccountName(dto.getAccountName());
            entity.setAccountNumber(dto.getAccountNumber());
            entity.setIfscCode(dto.getIfscCode());

            companydataRepository.save(entity);

            return "Company details updated successfully";

        } catch (Exception e) {

            log.error("Error updating company data", e);

            return "Company details update failed";
        }
    }
}
