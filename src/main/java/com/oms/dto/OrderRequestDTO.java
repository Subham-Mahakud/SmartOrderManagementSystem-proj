package com.oms.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {

	@NotNull(message = "Customer id can't be null")
	private Long customerId;
	
	@NotEmpty(message = "Items can't be empty")
	@NotNull(message = "Items can't be empty")
	private List<OrderItemRequestDTO> items;
}
