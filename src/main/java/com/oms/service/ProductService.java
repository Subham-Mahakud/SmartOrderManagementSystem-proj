package com.oms.service;

import java.util.List;

import com.oms.dto.ProductInsertDTO;
import com.oms.entity.Product;

import jakarta.validation.Valid;

public interface ProductService {

	Product addProduct(@Valid ProductInsertDTO productDto);

	Product updatePriceOfProduct(Long id, Double price);

	Product getById(Long id);

	List<Product> getAllProduct();

}
