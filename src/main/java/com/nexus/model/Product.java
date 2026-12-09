package com.nexus.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "Product name can't be blank")
    private String name;

    @NotNull(message = "Price can't be null")
    private BigDecimal price;

    @NotBlank(message = "Description can't be blank")
    private String description;

    @NotBlank(message = "Quantity can't be blank")
    @NotNull(message = "Quantity can't be null")
    private BigDecimal quantity;

    @Enumerated(EnumType.STRING)
    private MeasurementUnit unit;

}
