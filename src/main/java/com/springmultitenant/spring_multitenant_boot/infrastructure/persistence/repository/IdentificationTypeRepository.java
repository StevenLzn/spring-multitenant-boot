package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.IdentificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface IdentificationTypeRepository extends JpaRepository<IdentificationType, UUID> {
    List<IdentificationType> findByIsActiveTrue();

    List<IdentificationType> findByIsActiveTrueOrderByNameAsc();

    Optional<IdentificationType> findByCode(String code);

    Optional<IdentificationType> findByName(String name);

    boolean existsByCode(String code);
}
