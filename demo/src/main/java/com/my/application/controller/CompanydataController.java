
package com.my.application.controller;

import com.my.application.entity.CompanydataEntity;
import com.my.application.model.CompanydataDTO;
import com.my.application.service.CompanydataService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class CompanydataController {

    @Autowired
    private CompanydataService companydataService;

    // SAVE COMPANY DETAILS
    @PostMapping("/savecompanydetail")
    public String postCompanydata(
            @RequestBody CompanydataDTO companydataDTO) {

        System.out.println(companydataDTO);

        return companydataService.savecompanydata(companydataDTO);
    }

    // GET COMPANY DETAILS
    @GetMapping("/getcompanydetail")
    public List<CompanydataEntity> getcompanydata() {

        return companydataService.getComponydeteil();
    }

    // UPDATE COMPANY DETAILS
    @PutMapping("/updatecompanydetail")
    public String updateCompanydata(
            @RequestBody CompanydataDTO companydataDTO) {

        return companydataService.updateCompanyData(companydataDTO);
    }
}
