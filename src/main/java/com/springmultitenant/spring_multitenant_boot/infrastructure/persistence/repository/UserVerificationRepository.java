package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.UserVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserVerificationRepository extends JpaRepository<UserVerification, UUID> {
    List<UserVerification> findByUserIdOrderByCreatedAtDesc(UUID userId);

    Optional<UserVerification> findByUserIdAndToken(UUID userId, String token);

    Optional<UserVerification> findByToken(String token);

    Optional<UserVerification> findFirstByUserIdAndConfirmedAtIsNullOrderByCreatedAtDesc(UUID userId);

    boolean existsByUserIdAndConfirmedAtIsNull(UUID userId);

}
