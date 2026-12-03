package com.productcart.dtos;

public record AddToCartRequest(int productId,int quantity,int userId) {}