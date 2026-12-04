package com.my.application.service;

import com.my.application.entity.ClientEntity;
import com.my.application.model.ClientDTO;
import com.my.application.repository.ClientRepoitory;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Log4j2
public class ClientDataService {
    @Autowired
    private ClientRepoitory clientRepoitory;

    public String saveClientdata(ClientDTO clientDTO){
        ClientEntity clientEntity = new ClientEntity();
        String str=clientDTO.getDate().substring(0,10);
        clientEntity.setDate(str);
        clientEntity.setCustomerName(clientDTO.getCustomerName());
        clientEntity.setNumberOfBags(clientDTO.getNumberOfBags());
        clientEntity.setBagRate(clientDTO.getBagRate());
        clientEntity.setPaddyType(clientDTO.getPaddyType());
        clientEntity.setRateOfBags(clientDTO.getRateOfBags());
        clientEntity.setCommission(clientDTO.getCommission());
        clientEntity.setCommissionAmount(clientDTO.getCommissionAmount());
        clientEntity.setSubofcommission(clientDTO.getSubofcommission());
        clientRepoitory.save(clientEntity);
        return "data added successfully";
    }
    public List<ClientEntity> getAllClients(){
        return clientRepoitory.findAll();
    }
}
