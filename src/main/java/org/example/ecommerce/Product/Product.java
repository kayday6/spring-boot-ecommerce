package org.example.ecommerce.Product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Entity
@NoArgsConstructor


@Table(name = "Products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Setter
    private String name;
    @Setter
    private BigDecimal price;
    public Product(String name, BigDecimal price) {
        this.name = name;
        this.price = price;




    }


}
