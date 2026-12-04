
package com.my.application.controller;

import com.my.application.entity.DirectpurchaseEntity;
import com.my.application.model.DirectpurchaseDTO;
import com.my.application.service.DirectpurchaseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class DirectpurchaseController {

    @Autowired
    private DirectpurchaseService directpurchaseService;

    // SAVE PURCHASE DATA
    @PostMapping("/savepurchasedata")
    public String savepurchasedata(
            @RequestBody DirectpurchaseDTO directpurchaseDTO) {

        return directpurchaseService.savepurchasedata(directpurchaseDTO);
    }

    // GET PURCHASE DATA
    @GetMapping("/getpurchasedata")
    public List<DirectpurchaseEntity> getpurchasedata() {

        return directpurchaseService.getpurchasedata();
    }
}
