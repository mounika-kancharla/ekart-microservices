package com.productcart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.productcart.model.Cart;

public interface ICartRepository extends JpaRepository<Cart, Integer>{

	//derived query
	
	Optional<Cart> findByUserId(int userId);
	
	// use native query
	// this id dml - so add @Modifying
	@Modifying
	@Query(value="delete from cart where user_id=?1",nativeQuery = true)
	void deleteByUserId(int userId);
}