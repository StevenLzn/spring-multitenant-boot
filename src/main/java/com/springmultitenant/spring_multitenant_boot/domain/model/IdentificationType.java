package com.springmultitenant.spring_multitenant_boot.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "identification_type")
public class IdentificationType {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "El código no puede ser nulo")
    @Size(max = 5, message = "El código no debe exceder los 5 caracteres")
    @Column(unique = true, nullable = false, length = 5)
    private String code;

    @NotNull(message = "El nombre no puede ser nulo")
    @Size(max = 30, message = "El nombre no debe exceder los 30 caracteres")
    @Column(nullable = false, length = 30)
    private String name;

    @NotNull(message = "La descripción no puede ser nula")
    @Size(max = 100, message = "La descripción no debe exceder los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String description;

    @NotNull(message = "El tamaño máximo no puede ser nulo")
    @Min(value = 1, message = "El tamaño máximo debe ser al menos 1")
    @Max(value = 50, message = "El tamaño máximo no debe exceder 50")
    @Column(name = "max_length", nullable = false)
    private Integer maxLength;

    @Column(name = "requires_validation", nullable = false)
    private boolean requiresValidation = false;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public IdentificationType() {
    }

    public IdentificationType(String code, String name, String description, Integer maxLength, boolean requiresValidation, boolean isActive) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.maxLength = maxLength;
        this.requiresValidation = requiresValidation;
        this.isActive = isActive;
    }

    public UUID getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
    }

    public boolean requiresValidation() {
        return requiresValidation;
    }

    public void setRequiresValidation(boolean requiresValidation) {
        this.requiresValidation = requiresValidation;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void activate() {
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IdentificationType that = (IdentificationType) o;
        return Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }

    @Override
    public String toString() {
        return "IdentificationType{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
