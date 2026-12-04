package com.my.application.repository;

import com.my.application.entity.CompanydataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanydataRepository extends JpaRepository<CompanydataEntity, Long> {
}
