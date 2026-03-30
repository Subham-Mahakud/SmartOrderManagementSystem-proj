package com.oms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemResponseDTO {

	private Long productId;
    private String productName;
    private Double price;
    private Integer quantity;
    private Double  subtotal;
}
