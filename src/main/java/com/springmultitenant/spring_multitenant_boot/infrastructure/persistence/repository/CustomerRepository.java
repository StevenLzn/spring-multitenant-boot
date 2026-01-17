package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {
    List<Customer> findByWorkspaceId(UUID workspaceId);

    Optional<Customer> findByWorkspaceIdAndIdentificationNumber(UUID workspaceId, String identificationNumber);

    Optional<Customer> findByWorkspaceIdAndEmail(UUID workspaceId, String email);

    boolean existsByWorkspaceIdAndIdentificationNumber(UUID workspaceId, String identificationNumber);

}
