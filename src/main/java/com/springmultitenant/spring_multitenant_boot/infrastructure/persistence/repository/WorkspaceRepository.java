package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.Workspace;
import com.springmultitenant.spring_multitenant_boot.domain.model.WorkspaceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface WorkspaceRepository extends JpaRepository<Workspace, UUID> {

    List<Workspace> findByStatusOrderByCreatedAtDesc(WorkspaceStatus status);

    List<Workspace> findBySectorOrderByCreatedAtDesc(String sector);

    Optional<Workspace> findByName(String name);

    Optional<Workspace> findByRut(String rut);

    boolean existsByRut(String rut);

}
