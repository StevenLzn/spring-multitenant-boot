package com.springmultitenant.spring_multitenant_boot.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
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
        name = "product",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_product_workspace_code",
                        columnNames = {"workspace_id", "code"}
                ),
                @UniqueConstraint(
                        name = "uk_product_workspace_barcode",
                        columnNames = {"workspace_id", "barcode"}
                )
        }
)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "El workspace no puede ser nulo")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workspace_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_product_workspace"))
    private Workspace workspace;

    @NotNull(message = "El código no puede ser nulo")
    @Size(max = 50, message = "El código no debe exceder los 50 caracteres")
    @Column(nullable = false, length = 50)
    private String code;

    @Size(max = 50, message = "El código de barras no debe exceder los 50 caracteres")
    @Column(length = 50)
    private String barcode;

    @NotNull(message = "El nombre no puede ser nulo")
    @Size(max = 200, message = "El nombre no debe exceder los 200 caracteres")
    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "La categoría no puede ser nula")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false, foreignKey =
    @ForeignKey(name = "fk_product_category"))
    private ProductCategory category;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit_measure", length = 10)
    private UnitMeasure unitMeasure;

    @NotNull(message = "El precio no puede ser nulo")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "is_active")
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Product() {
    }

    public Product(Workspace workspace, String code, String barcode, String name, String description, ProductCategory category, UnitMeasure unitMeasure, BigDecimal price) {
        this.workspace = workspace;
        this.code = code;
        this.barcode = barcode;
        this.name = name;
        this.description = description;
        this.category = category;
        this.unitMeasure = unitMeasure;
        this.price = price;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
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

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public UnitMeasure getUnitMeasure() {
        return unitMeasure;
    }

    public void setUnitMeasure(UnitMeasure unitMeasure) {
        this.unitMeasure = unitMeasure;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isActive() {
        return isActive;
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
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(
                workspace != null ? workspace.getId() : null,
                product.workspace != null ? product.workspace.getId() : null
        ) && Objects.equals(code, product.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                workspace != null ? workspace.getId() : null,
                code
        );
    }

    @Override
    public String toString() {
        return "Product{" +
                "code='" + code + '\'' +
                ", barcode='" + barcode + '\'' +
                ", name='" + name + '\'' +
                ", unitMeasure='" + unitMeasure + '\'' +
                ", price=" + price +
                '}';
    }
}
