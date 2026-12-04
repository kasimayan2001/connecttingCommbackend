package com.my.application.repository;

import com.my.application.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepoitory extends JpaRepository<ClientEntity, Long> {
}
