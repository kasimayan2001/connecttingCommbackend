package com.my.application.service;
import lombok.extern.log4j.Log4j2;
import com.my.application.entity.CustomerEntity;
import com.my.application.model.CustomerDTO;
import com.my.application.repository.Customerrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@Log4j2
public class CustomerDataService {
    @Autowired
    private Customerrepository customerrepository;
    public String saveCustomerdata(CustomerDTO customerDTO){
        try {
            CustomerEntity customerEntity =new CustomerEntity();
            customerEntity.setSno(customerDTO.getSno());
            String str=customerDTO.getDate().substring(0,10);
            customerEntity.setDate(str);
            System.out.println(str);
            customerEntity.setCustomerName(customerDTO.getCustomerName());
            customerEntity.setNoOfBags(customerDTO.getNoOfBags());
            customerEntity.setRatePerBags(customerDTO.getRatePerBags());
            customerEntity.setKilo(customerDTO.getKilo());
            String Kilorate = customerDTO.getKilorate().substring(0,customerDTO.getKilorate().indexOf("."));
            customerEntity.setKilorate(Kilorate);
            customerEntity.setPaddyType(customerDTO.getPaddyType());

            customerEntity.setTotalofbagsandrate(customerDTO.getTotalofbagsandrate());
            customerEntity.setCommissionPercent(customerDTO.getCommissionPercent());
            String Commission = customerDTO.getCommissionAmount().substring(0,customerDTO.getCommissionAmount().indexOf("."));
            customerEntity.setCommissionAmount(Commission);
            String SubCommission = customerDTO.getSubofcommission().substring(0,customerDTO.getSubofcommission().indexOf("."));
            customerEntity.setSubofcommission(SubCommission);
            customerEntity.setTransportbags(customerDTO.getTransportbags());
            customerEntity.setTrpbags(customerDTO.getTrpbags());
            customerEntity.setTramount(customerDTO.getTramount());
            customerEntity.setSuboftransport(customerDTO.getSuboftransport());
            customerEntity.setLabourbags(customerDTO.getLabourbags());
            customerEntity.setLrpbags(customerDTO.getLrpbags());
            customerEntity.setLramount(customerDTO.getLramount());
            customerEntity.setSuboflabour(customerDTO.getSuboflabour());
            String totalamount = customerDTO.getTotalamount().substring(0, customerDTO.getTotalamount().indexOf("."));
            customerEntity.setTotalamount(totalamount);
            customerrepository.save(customerEntity);
        }catch (Exception e){
            log.error(e.getMessage());
        }
        return "Customer data Succussfully entered";
    }
    public List<CustomerEntity> getAllCustomers() {

        return customerrepository.findAll();
    }
    public Optional<CustomerEntity> getCutomerdetail(long sno) {
        return customerrepository.findById(sno);
    }



    public void DeleteCustomer (long sno){
        if(customerrepository.existsById(sno)){
            customerrepository.deleteById(sno);
        }else {
            throw new IllegalArgumentException("customer not found with"+sno );
        }
      //  reorderCustomers();
    }
    //private void reorderCustomers() {
        // Get all remaining customers
      //  List<CustomerEntity> remainingCustomers = customerrepository.findAll();

        // Sort customers by their current sno (ascending order)
        //remainingCustomers.sort(Comparator.comparingLong(CustomerEntity::getSno));

        // Update sno for each customer sequentially
        //long newSno = 1;
        //for (CustomerEntity customerEntity : remainingCustomers) {
          //  customerEntity.setSno(newSno);  // Set new sno
            //customerrepository.save(customerEntity);  // Save updated customer
            //newSno++;
      //  }
    //}
}

