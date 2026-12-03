package com.productcart.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.productcart.dtos.ProductDto;

@FeignClient(name = "product-catalogview")
public interface ICatalogViewFeignClient {
	

	@GetMapping("/catalogview/v1/products/id/{productId}")
	ProductDto getById(@PathVariable int productId);

}
 