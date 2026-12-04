package com.my.application.repository;

import com.my.application.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Customerrepository extends JpaRepository<CustomerEntity,Long> {
}
