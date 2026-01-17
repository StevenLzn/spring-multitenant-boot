package com.springmultitenant.spring_multitenant_boot.infrastructure.persistence.repository;

import com.springmultitenant.spring_multitenant_boot.domain.model.User;
import com.springmultitenant.spring_multitenant_boot.domain.model.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    List<User> findByStatusOrderByFirstNameAsc(UserStatus status);

    Optional<User> findByEmail(String email);

    Optional<User> findByIdentificationNumber(String identificationNumber);

    boolean existsByEmail(String email);

    boolean existsByIdentificationNumber(String identificationNumber);
}
