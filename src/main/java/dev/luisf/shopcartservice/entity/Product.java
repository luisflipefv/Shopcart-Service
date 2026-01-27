package dev.luisf.shopcartservice.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class Product {
    @Id
    private Long id;
    private String title;
    private BigDecimal price;
    private Integer quantity;
}
