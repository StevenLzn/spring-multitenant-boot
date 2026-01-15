package com.springmultitenant.spring_multitenant_boot.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "workspace")
public class Workspace {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "El nombre no puede ser nulo")
    @Size(max = 100, message = "El nombre no debe exceder los 100 caracteres")
    @Column(nullable = false, length = 100)
    private String name;

    @NotNull(message = "El RUT no puede ser nulo")
    @Size(max = 15, message = "El RUT no debe exceder los 15 caracteres")
    @Column(unique = true, nullable = false, length = 15)
    private String rut;

    @NotNull(message = "El sector no puede ser nulo")
    @Size(max = 50, message = "El sector no debe exceder los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String sector;

    @Size(max = 50, message = "El régimen tributario no debe exceder los 50 caracteres")
    @Column(name = "tax_regime", length = 50)
    private String taxRegime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private WorkspaceStatus status = WorkspaceStatus.PENDIENTE;

    @Size(max = 500, message = "La URL del logo no debe exceder los 500 caracteres")
    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Workspace() {
    }

    public Workspace(String name, String rut, String sector) {
        this.name = name;
        this.rut = rut;
        this.sector = sector;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getTaxRegime() {
        return taxRegime;
    }

    public void setTaxRegime(String taxRegime) {
        this.taxRegime = taxRegime;
    }

    public WorkspaceStatus getStatus() {
        return status;
    }

    public void setStatus(WorkspaceStatus status) {
        this.status = status;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Workspace workspace = (Workspace) o;
        return Objects.equals(rut, workspace.rut);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(rut);
    }

    @Override
    public String toString() {
        return "Workspace{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rut='" + rut + '\'' +
                ", status=" + status +
                '}';
    }
}
