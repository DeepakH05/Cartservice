package com.dustore.cart_service.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Product {

    private Long id;
    private String name;
    private double price;
    private String category;  // optional if your JSON has it
    private String offer;     // optional if your JSON has it

    @JsonProperty("imageUrl") // maps JSON "imageUrl" to this field
    private String image;
}