package com.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.product.dto.ProductRequest;
import com.product.dto.ProductResponse;
import com.product.entity.ProductEntity;
import com.product.repository.ProductRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
	
	private final ProductRepo productRepo;

	public void createProduct(ProductRequest productRequest) {
		ProductEntity productEntity = ProductEntity.builder()
				.name(productRequest.getName())
				.description(productRequest.getDescription())
				.price(productRequest.getPrice())
				.build();
		
		productRepo.save(productEntity);
		log.info("Product {} is saved", productEntity.getId());
		
	}
	
	public List<ProductResponse> getAllProduct() {
		List<ProductEntity> productEntities = productRepo.findAll();
		return productEntities.stream().map(this::mapToProductResponse).toList();
	}
	
	private ProductResponse mapToProductResponse(ProductEntity productEntity) {
		return ProductResponse.builder()
				.id(productEntity.getId())
				.name(productEntity.getName())
				.description(productEntity.getDescription())
				.price(productEntity.getPrice())
				.build();
	}

}
