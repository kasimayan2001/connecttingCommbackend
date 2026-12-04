
package com.my.application.service;

import com.my.application.entity.DirectpurchaseEntity;
import com.my.application.model.DirectpurchaseDTO;
import com.my.application.repository.DirectpurchaseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DirectpurchaseService {

    @Autowired
    private DirectpurchaseRepository directpurchaseRepository;

    // SAVE PURCHASE DATA
    public String savepurchasedata(DirectpurchaseDTO dto) {

        DirectpurchaseEntity entity = new DirectpurchaseEntity();

        entity.setDate(dto.getDate());
        entity.setCustomerName(dto.getCustomerName());
        entity.setNoOfBags(dto.getNoOfBags());
        entity.setPaddyType(dto.getPaddyType());
        entity.setRatePerBags(dto.getRatePerBags());
        entity.setWeighbridgeweight(dto.getWeighbridgeweight());
        entity.setBagweight(dto.getBagweight());
        entity.setKilo(dto.getKilo());
        entity.setKilorate(dto.getKilorate());
        entity.setTotal(dto.getTotal());

        directpurchaseRepository.save(entity);

        return "Purchase data saved successfully";
    }

    // GET ALL PURCHASE DATA
    public List<DirectpurchaseEntity> getpurchasedata() {

        return directpurchaseRepository.findAll();
    }
}
