package com.productcatalog.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.productcatalog.config.ProductMapper;
import com.productcatalog.dtos.CategoryDto;
import com.productcatalog.model.Category;
import com.productcatalog.repository.ICategoryRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true )
public class CategoryServiceImpl implements ICategoryService{

	// private final keyword is added using @FieldDefaults
	ICategoryRepository categoryRepository;
	ProductMapper mapper;
	@Override
	public void addCategory(CategoryDto categoryDto) {
		Category category = mapper.toCategoryEntity(categoryDto);
		categoryRepository.save(category);
	}

	@Override
	public void updateCategory(CategoryDto categoryDto) {
		Category category = mapper.toCategoryEntity(categoryDto);
		categoryRepository.save(category);		
	}

	@Override
	public void deleteCategory(int categoryId) {
		categoryRepository.deleteById(categoryId);
		
	}

	@Override
	public CategoryDto getById(int categoryId) {
		Category category = categoryRepository.findById(categoryId)
				  .orElseThrow(()->new RuntimeException("category not found"));
				return mapper.toCategoryDto(category);
	}

	@Override
	public List<CategoryDto> getAll() {
		//get the sorted list
		Sort sort =  Sort.by("categoryName"); //pass the instance variable name
		List<Category> categories = categoryRepository.findAll(sort);
		
		List<CategoryDto> categoryDtos = categories
						  		.stream()
						  		.map(category->mapper.toCategoryDto(category))
						  		.toList();
		return categoryDtos;
	}

}