package com.oms.service;

import java.util.List;

import com.oms.dto.OrderRequestDTO;
import com.oms.dto.OrderResponseDTO;

public interface OrderService {

	OrderResponseDTO placeAnOrder(OrderRequestDTO orderRequest);

	OrderResponseDTO getOrderById(Long id);

	List<OrderResponseDTO> getCustomerAllOrders(Long id);

}
