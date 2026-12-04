package com.my.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.my.application.entity.RegisterDataEntity;

@Repository
public interface RegisterDataRepository
        extends JpaRepository<RegisterDataEntity, Long> {

    RegisterDataEntity findByUsername(String username);


}