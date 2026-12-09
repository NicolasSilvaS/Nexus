package com.nexus.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Carts")
@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;



    //Relationships lol
    @OneToMany(mappedBy = "cart")
    private CartItem cartItem;

    @OneToOne
    @JoinColumn(name = "customer_id", unique = true)
    private Customer customer;
}
