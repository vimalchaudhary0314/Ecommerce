package com.vimal.ecom.services.customer;

import java.util.List;

import com.vimal.ecom.dto.ProductDetailDto;
import com.vimal.ecom.dto.ProductDto;

public interface CustomerProductService {
	List<ProductDto> getAllProducts();

	List<ProductDto> getAllProductsByName(String name);
	
	ProductDetailDto getProductDetailById(Long productId);

}
