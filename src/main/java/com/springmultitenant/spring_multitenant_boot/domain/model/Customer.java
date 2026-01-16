package com.springmultitenant.spring_multitenant_boot.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(
        name = "customer",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_customer_workspace_identification",
                        columnNames = {"workspace_id", "identification_number"}
                )
        }
)
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "El workspace no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workspace_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_customer_workspace"))
    private Workspace workspace;

    @NotNull(message = "El número de identificación no puede ser nulo")
    @Size(max = 50, message = "El número de identificación no debe exceder los 50 caracteres")
    @Column(name = "identification_number", nullable = false, length = 50)
    private String identificationNumber;

    @NotNull(message = "El tipo de identificación no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "identification_type_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_customer_identification_type"))
    private IdentificationType identificationType;

    @NotNull(message = "El nombre no puede ser nulo")
    @Size(max = 150, message = "El nombre no puede exceder los 150 caracteres")
    @Column(nullable = false, length = 150)
    private String name;

    @NotNull(message = "El correo electrónico no puede ser nulo")
    @Size(max = 150, message = "El correo electrónico no debe exceder los 150 caracteres")
    @Email(message = "El formato del correo electrónico no es válido")
    @Column(nullable = false, length = 150)
    private String email;

    @Size(max = 20, message = "El teléfono no debe exceder los 20 caracteres")
    @Column(length = 20)
    private String phone;

    @Size(max = 300, message = "La dirección no debe exceder los 300 caracteres")
    @Column(length = 300)
    private String address;

    @Size(max = 50, message = "La ciudad no debe exceder los 50 caracteres")
    @Column(length = 50)
    private String city;

    @Column(name = "discount_percentage", precision = 5, scale = 2)
    private BigDecimal discountPercentage;

    @Column(name = "is_active")
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Customer() {
    }

    public Customer(Workspace workspace, String identificationNumber, IdentificationType identificationType, String name, String email, String phone, String address, String city, BigDecimal  discountPercentage) {
        this.workspace = workspace;
        this.identificationNumber = identificationNumber;
        this.identificationType = identificationType;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.discountPercentage = discountPercentage;
        this.isActive = true;
    }

    public UUID getId() {
        return id;
    }

    public Workspace getWorkspace() {
        return workspace;
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public IdentificationType getIdentificationType() {
        return identificationType;
    }

    public void setIdentificationType(IdentificationType identificationType) {
        this.identificationType = identificationType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public BigDecimal  getDiscountPercentage() {
        return discountPercentage;
    }

    public void setDiscountPercentage(BigDecimal  discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public boolean isActive() {
        return isActive;
    }

    public void activate() {
        this.isActive = true;
    }

    public void deactivate() {
        this.isActive = false;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return Objects.equals(
                workspace != null ? workspace.getId() : null,
                customer.workspace != null ? customer.workspace.getId() : null
        ) && Objects.equals(identificationNumber, customer.identificationNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                workspace != null ? workspace.getId() : null,
                identificationNumber
        );
    }

    @Override
    public String toString() {
        return "Customer{" +
                "identificationNumber='" + identificationNumber + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", city='" + city + '\'' +
                ", discountPercentage=" + discountPercentage +
                '}';
    }
}
