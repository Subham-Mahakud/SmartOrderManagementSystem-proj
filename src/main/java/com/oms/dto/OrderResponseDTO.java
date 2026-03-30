package com.oms.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.oms.utility.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

	private Long orderId;
	private String orderNumber;
	private Double totalAmount;
	private OrderStatus orderStatus;
	private String customerName;
	private List<String> productNames;
	private LocalDateTime orderDate;
	private CustomerSummaryDTO customer;
	private List<OrderItemResponseDTO> items;

}
