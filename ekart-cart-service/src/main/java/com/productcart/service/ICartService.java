package com.productcart.service;

import com.productcart.dtos.CartDto;

public interface ICartService {

	String addToCart( int userId,int productId, int quantity);
	CartDto removeFromCart( int userId,int productId, int quantity); // remove one item from cart
	String updateCart( int userId,int productId, int quantity); // to increase quantity or add new item
	CartDto viewCart(int userId);
	void deleteCart(int userId); //delete the whole cart
	
	
}