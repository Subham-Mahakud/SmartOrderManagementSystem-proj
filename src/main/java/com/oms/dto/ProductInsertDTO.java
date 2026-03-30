package com.oms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductInsertDTO {

	@NotBlank(message = "Product name is required")
	private String productName;
	
	@NotBlank(message = "Category name is required")
	private String category;
	
	@NotNull(message = "Price is required")
	@Positive(message = "Price must be greater than 0")
	private Double price;
	
	@NotNull(message = "Stock quantity is required")
	@PositiveOrZero(message = "Stock cannot be negative")
	private Integer stockQuantity;
	
	@NotNull(message = "Active status must be specified")
	private Boolean active;
}
