package com.productcart.dtos;

import java.util.Set;

import com.productcart.model.CartItem;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CartDto {

	private Integer cartId;
	private Set<CartItem> cartItems;
	private double totalPrice;
}