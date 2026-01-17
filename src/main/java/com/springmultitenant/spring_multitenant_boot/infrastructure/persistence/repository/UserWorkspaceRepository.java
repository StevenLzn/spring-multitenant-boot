package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.UserWorkspace;
import com.springmultitenant.spring_multitenant_boot.domain.model.UserWorkspaceId;
import com.springmultitenant.spring_multitenant_boot.domain.model.UserWorkspaceRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserWorkspaceRepository extends JpaRepository<UserWorkspace, UserWorkspaceId> {
    List<UserWorkspace> findByIdUserId(UUID userId);

    List<UserWorkspace> findByIdWorkspaceId(UUID workspaceId);

    List<UserWorkspace> findByIdUserIdAndRole(UUID userId, UserWorkspaceRole role);

    boolean existsByIdUserIdAndIdWorkspaceId(UUID userId, UUID workspaceId);

}
