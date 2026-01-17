package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, UUID> {
    List<ProductCategory> findByWorkspaceId(UUID workspaceId);

    Optional<ProductCategory> findByWorkspaceIdAndName(UUID workspaceId, String name);

    boolean existsByWorkspaceIdAndName(UUID workspaceId, String name);
}
