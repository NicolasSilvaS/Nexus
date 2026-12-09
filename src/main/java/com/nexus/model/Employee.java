package com.nexus.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "Employees")
@Entity
@DiscriminatorValue("Employee")
public class Employee extends User {
    @Enumerated(EnumType.STRING)
    private EmployeeType type;

    @NotBlank(message = "Phone number can't be blank")
    private String corporatePhone;

    @NotBlank(message = "ID card can't be blank")
    @Column(unique = true)
    private String idBarcode;
}
