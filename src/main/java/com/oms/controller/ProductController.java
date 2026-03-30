package com.oms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.oms.dto.ProductInsertDTO;
import com.oms.entity.Product;
import com.oms.reponse.ResponseMessage;
import com.oms.service.ProductService;
import com.oms.utility.Status;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
	
	@Autowired
	private ProductService productService;

	// Add a product
	@PostMapping
	public ResponseEntity<ResponseMessage> addProductToInventory(@Valid @RequestBody ProductInsertDTO productDto) {
		
		Product product = productService.addProduct(productDto);
		
		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Product added successfully", product);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	// Update product price
	@PutMapping("/{id}/price")
	public ResponseEntity<ResponseMessage> updateProductPrice(@PathVariable Long id, @RequestParam @Positive Double price) {

		Product product = productService.updatePriceOfProduct(id,price);
		
		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Product updated successfully", product);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

	// Get product by ID
	@GetMapping("/{id}")
	public ResponseEntity<ResponseMessage> getProductById(@PathVariable Long id) {

		Product product = productService.getById(id);
		
		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Product fetched successfully", product);
		return ResponseEntity.status(HttpStatus.OK).body(message);		
	}

	// Get all products
	@GetMapping
	public ResponseEntity<ResponseMessage> getAllProducts() {

		List<Product> allProduct = productService.getAllProduct();
		
		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"All products fetched successfully", allProduct);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

}
