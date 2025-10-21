package com.health.dto;

import com.health.model.Category;
import com.health.model.Family;
import com.health.model.Laboratory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Integer idProduct; // Puede ser nulo para POST

    @NotNull
    @Size(min = 3, max = 100)
    private String name;

    @Size(max = 255)
    private String description;

    @Size(min = 3, max = 50)
    private String presentation;

    @NotNull
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0.00")
    private Double unitPrice;

    @NotNull
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    private LocalDate expired; // Fecha de expiración (opcional en el request)

    private CategoryDTO category;
    private FamilyDTO family;
    private LaboratoryDTO laboratory;

    @NotNull(message = "La categoría es obligatoria")
    private Integer idCategory;

    @NotNull(message = "La familia es obligatoria")
    private Integer idFamily;

    @NotNull(message = "El laboratorio es obligatorio")
    private Integer idLaboratory;
}