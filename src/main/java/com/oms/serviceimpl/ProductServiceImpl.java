package com.oms.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.oms.dto.ProductInsertDTO;
import com.oms.entity.Product;
import com.oms.exception.ResourceNotFoundException;
import com.oms.repository.ProductRepository;
import com.oms.service.ProductService;

import jakarta.validation.Valid;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;

	@Override
	public Product addProduct(@Valid ProductInsertDTO productDto) {

		Product product = new Product();
		product.setProductName(productDto.getProductName());
		product.setCategory(productDto.getCategory());
		product.setPrice(productDto.getPrice());
		product.setStockQuantity(productDto.getStockQuantity());
		product.setActive(productDto.getActive());

		Product save = productRepository.save(product);
		return save;

	}

	@Override
	@CacheEvict(value = "products", key = "#id")
	public Product updatePriceOfProduct(Long id, Double price) {

		Optional<Product> byId = productRepository.findById(id);
		Product product = byId.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

		product.setPrice(price);

		return productRepository.save(product);
	}

	@Override
	@Cacheable(value = "products", key = "#id")
	public Product getById(Long id) {

		Optional<Product> byId = productRepository.findById(id);
		Product product = byId.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
		return product;

	}

	@Override
	public List<Product> getAllProduct() {

		List<Product> all = productRepository.findAll();
		return all;
	}

}
