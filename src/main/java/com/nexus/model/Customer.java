package com.nexus.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "Customers")
@Entity
@DiscriminatorValue("Customer")
public class Customer extends User {


    @OneToOne(mappedBy = "customer")
    private Cart cart;


}
