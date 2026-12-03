package com.productcart.service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productcart.dtos.CartDto;
import com.productcart.dtos.ProductDto;
import com.productcart.exception.CartNotFoundException;
import com.productcart.feign.ICatalogViewFeignClient;
import com.productcart.model.Cart;
import com.productcart.model.CartItem;
import com.productcart.repository.ICartRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements ICartService {

	private final ICartRepository repository;
	private final ModelMapper mapper;
	private final ICatalogViewFeignClient feignClient;

	@Override
	public String addToCart( int userId, int productId, int quantity) {
		// check if a cart is available for user
		Optional<Cart> cartopt = repository.findByUserId(userId);
		// if user Id is presernt return the cart
		Cart cart = cartopt.orElseGet(() -> {
			// if no create a new cart object
			Cart newcart = new Cart();
			newcart.setCartItems(new HashSet<>());
			return newcart; // return the cart
		});
		// set the userId
		cart.setUserId(userId);
		// use openfeign call catalog view service to check if product is available
		// if yes get the product
		ProductDto product = feignClient.getById(productId);
		System.out.println(product);
//		check if the cart has cartItems
		if (cart.getCartItems().isEmpty()) {
			// create a cartItem object
			CartItem cartItem = new CartItem();
			// set the values
			cartItem.setProductId(productId);
			cartItem.setPrice(product.price()); // using record
			cartItem.setProductName(product.productName());
			cartItem.setQuantity(quantity);
			// add the cartItem to the cartItems set
			cart.getCartItems().add(cartItem);
			System.out.println("first....."+cart);
		} else {

			// if the cart is already available with items get the existing one
			Set<CartItem> existingCartItems = cart.getCartItems();
			System.out.println("existing...."+existingCartItems);
			// iterate and check if the cart has this product Id already
			Optional<CartItem> optCartItem = existingCartItems.stream()
					.filter(cartItem -> cartItem.getProductId() == productId).findFirst();
			// if the cartItem already exists
			if (optCartItem.isPresent()) {
				CartItem existingCartItem = optCartItem.get();
				// increase the quantity - old+new quantity
				existingCartItem.setQuantity(quantity + existingCartItem.getQuantity());
				System.out.println(existingCartItem+".....new one");
			} else {
				// this is a new product
				// create a cartItem object and add to existing cartItems
				CartItem ncartItem = new CartItem();
				// set the values
				ncartItem.setProductId(productId);
				ncartItem.setPrice(product.price());
				ncartItem.setProductName(product.productName());
				ncartItem.setQuantity(quantity);
				existingCartItems.add(ncartItem);
				System.out.println("existing "+cart);
			}
			// set the existing cartItems
			System.out.println(cart.getCartItems());
		}
		//set the total price
		double totalPrice = cart.calculateTotalPrice();
		cart.setTotalPrice(totalPrice);
		System.out.println("final... "+cart);
		//save the cart to the repo
		repository.save(cart);
		return "item added to cart";
	}

	@Override
	public CartDto removeFromCart(int userId, int productId, int quantity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String updateCart(int userId,int productId,  int quantity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public CartDto viewCart(int userId) {
		Optional<Cart> cartopt = repository.findByUserId(userId);
		// if user Id is presernt return the cart else throw exception
		Cart cart = cartopt.orElseThrow(() -> new CartNotFoundException("Your cart is empty"));
		CartDto cartDto = mapper.map(cart, CartDto.class);
		return cartDto;
	}

	// call within transaction
	@Transactional
	@Override
	public void deleteCart(int userId) {
//		repository.deleteByUserId(userId);
//		(or)
		// get the cart using userId
		Optional<Cart> cartopt = repository.findByUserId(userId);
		// if user Id is presernt return the cart else throw exception
		Cart cart = cartopt.orElseThrow(() -> new CartNotFoundException("Your cart is empty"));
		// use the builtin delete method
		repository.delete(cart);

	}
}