package com.example.demo.entity;

import lombok.Data;

@Data
public class Product {
    private String manufacturer;
    private String productName;
    private String summary;
    private String tags;
    private String description;
    private Integer price;
    private Integer stockQty;
    private String imageUrl;
    private float[] descriptionVec;
}
