package com.my.application.controller;
import com.my.application.entity.CustomerEntity;
import com.my.application.model.CustomerDTO;
import com.my.application.service.CustomerDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
public class CustomerController {
    @Autowired
    private CustomerDataService customerDataService;

    @CrossOrigin(origins = "*")
    @PostMapping("/save")
    public String postCustomerdata(@RequestBody CustomerDTO customerDTO) {
        return customerDataService.saveCustomerdata(customerDTO);
    }

    @CrossOrigin(origins = "*")
    @GetMapping("/customers")
    public List<CustomerEntity> getAllCustomers() {
        return customerDataService.getAllCustomers();
    }
    @CrossOrigin(origins = "*")
    @DeleteMapping("/customers/{sno}")
    public ResponseEntity<String>deleteCutomer(@PathVariable Long sno){
        try {
            customerDataService.DeleteCustomer(sno);
            return ResponseEntity.ok("Customer deleted successfully");
        }catch ( IllegalArgumentException e){
            return ResponseEntity.status(404).body("Customer not found");
        }catch (Exception e){
            return ResponseEntity.status(500).body("Failed to delete customer");
        }
    }

    @GetMapping("/customerdetail/{sno}")
    public Optional<CustomerEntity> getcustomer(@PathVariable Long sno){
        return customerDataService.getCutomerdetail(sno);
    }

}