package com.my.application.controller;

import com.my.application.entity.ClientEntity;
import com.my.application.model.ClientDTO;
import com.my.application.service.ClientDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClientController {
    @Autowired
    private ClientDataService clientDataService;
    @CrossOrigin(origins = "*")
    @PostMapping("/postclientdata")
    public String postClientDate (@RequestBody ClientDTO clientDTO){
      return   clientDataService.saveClientdata(clientDTO);
    }
    @CrossOrigin(origins = "*")
    @GetMapping("/client")
    public List<ClientEntity> Getclientdata(){
        return clientDataService.getAllClients();
    }

}
