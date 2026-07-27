package org.peenon.product.product;


import jakarta.persistence.*;
import lombok.*;
import org.peenon.product.category.Category;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity


public class Product {
    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String description;
    @Column(name = "availability_quantity")
    private double availableQuantity;
    private BigDecimal price;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
