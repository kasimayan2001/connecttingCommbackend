
package com.my.application.repository;

import com.my.application.entity.DirectpurchaseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DirectpurchaseRepository
        extends JpaRepository<DirectpurchaseEntity, Long> {
}
