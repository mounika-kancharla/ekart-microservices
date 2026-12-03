package com.productcart.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productcart.dtos.AddToCartRequest;
import com.productcart.dtos.CartDto;
import com.productcart.service.ICartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cart-service/v1")
@RequiredArgsConstructor
public class CartController {

	private final ICartService cartService;

	// http://localhost:8084/cart-service/v1/cart/add
	@PostMapping("/cart/add")
	ResponseEntity<String> addToCart(@RequestBody AddToCartRequest request) {
		String result = cartService.addToCart(request.userId(), request.productId(), request.quantity());
		return ResponseEntity.ok(result);

	}
	// http://localhost:8084/cart-service/v1/cart/remove
	@PostMapping("/cart/remove")
	ResponseEntity<CartDto> removeFromCart(@RequestBody AddToCartRequest request) {
		CartDto cartDto = cartService.removeFromCart( request.userId(),request.productId(), request.quantity());
		return ResponseEntity.ok(cartDto);
	}

	// http://localhost:8084/cart-service/v1/cart/update
	@PutMapping("/cart/update")
	ResponseEntity<String> updateCart(@RequestBody AddToCartRequest request) {
		String result = cartService.updateCart(request.userId(), request.productId(), request.quantity());
		return ResponseEntity.ok(result);
	}

	// http://localhost:8084/cart-service/v1/cart/view/1
	@GetMapping("/cart/view/{userId}")
	ResponseEntity<CartDto> viewCart(@PathVariable int userId) {
		CartDto cartDto = cartService.viewCart(userId);
		return ResponseEntity.ok(cartDto);
	}

	// http://localhost:8084/cart-service/v1/cart/clear/1
	@DeleteMapping("/cart/clear/{userId}")
	ResponseEntity<Void> deleteCart(@PathVariable int userId) {
		cartService.deleteCart(userId);
		return ResponseEntity.status(HttpStatus.OK).build();
	}

}