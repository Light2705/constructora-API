
package com.constructapp.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class MaterialDTO {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150)
    private String name;

    @Size(max = 500)
    private String description;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value="0.0", inclusive=false, message="El precio debe ser mayor a 0")
    private BigDecimal price;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 0, message="Cantidad mínima 0")
    private Integer quantity;

    @NotNull(message = "Supplier es obligatorio")
    private Long supplierId;

    public MaterialDTO() {}
    public Long getId(){ return id; } public void setId(Long id){ this.id = id; }
    public String getName(){ return name; } public void setName(String name){ this.name = name; }
    public String getDescription(){ return description; } public void setDescription(String description){ this.description = description; }
    public BigDecimal getPrice(){ return price; } public void setPrice(BigDecimal price){ this.price = price; }
    public Integer getQuantity(){ return quantity; } public void setQuantity(Integer quantity){ this.quantity = quantity; }
    public Long getSupplierId(){ return supplierId; } public void setSupplierId(Long supplierId){ this.supplierId = supplierId; }
}
