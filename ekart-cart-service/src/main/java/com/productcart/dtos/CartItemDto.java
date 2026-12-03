package com.productcart.dtos;

public record CartItemDto(Integer cartitemId, int productId, String productName,int quantity,double price) {}