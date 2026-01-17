package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByWorkspaceIdOrderByNameAsc(UUID workspaceId);

    List<Product> findByWorkspaceIdAndIsActiveTrueOrderByNameAsc(UUID workspaceId);

    List<Product> findByWorkspaceIdAndCategoryIdOrderByNameAsc(UUID workspaceId, UUID categoryId);

    Optional<Product> findByWorkspaceIdAndCode(UUID workspaceId, String code);

    Optional<Product> findByWorkspaceIdAndBarcode(UUID workspaceId, String barcode);

    boolean existsByWorkspaceIdAndCode(UUID workspaceId, String code);
}
