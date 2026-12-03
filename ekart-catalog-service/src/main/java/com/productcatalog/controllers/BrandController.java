package com.productcatalog.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productcatalog.dtos.BrandDto;
import com.productcatalog.service.IBrandService;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@RequestMapping("/product-api/v1")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BrandController {
	
	IBrandService brandService;
		
//	http://localhost:8081/product-api/v1/brands    (method is post)
	@PostMapping("/brands")
	ResponseEntity<Void> addBrand( @RequestBody BrandDto brandDto) {
		brandService.addBrand(brandDto);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	ResponseEntity<Void> updateBrand(@RequestBody BrandDto brandDto) {
		brandService.updateBrand(brandDto);
		return ResponseEntity.status(HttpStatus.ACCEPTED).build();
	}
	ResponseEntity<Void> deleteBrand(@PathVariable int brandId) {
		brandService.deleteBrand(brandId);
		return ResponseEntity.status(HttpStatus.OK).build();
	}
	ResponseEntity<BrandDto> getById(@PathVariable int brandId) {
		return ResponseEntity.ok(brandService.getById(brandId));

	}

}







