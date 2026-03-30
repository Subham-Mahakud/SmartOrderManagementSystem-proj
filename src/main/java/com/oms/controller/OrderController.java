package com.oms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oms.dto.OrderRequestDTO;
import com.oms.dto.OrderResponseDTO;
import com.oms.entity.Order;
import com.oms.reponse.ResponseMessage;
import com.oms.service.OrderService;
import com.oms.utility.Status;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	// Place an order (customer + multiple products)
	@PostMapping
	public ResponseEntity<ResponseMessage> placeOrder(@Valid @RequestBody OrderRequestDTO orderRequest) {

		OrderResponseDTO order = orderService.placeAnOrder(orderRequest);

		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Order placed successfully", order);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	// Get order by orderId
	@GetMapping("/{id}")
	public ResponseEntity<ResponseMessage> getOrderById(@PathVariable Long id) {

		OrderResponseDTO order = orderService.getOrderById(id);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Order fetched successfully", order);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

	// Get all orders of a customer
	@GetMapping("/customer/{customerId}")
	public ResponseEntity<ResponseMessage> getAllOrdersOfCustomer(@PathVariable Long customerId) {

		List<OrderResponseDTO> orders = orderService.getCustomerAllOrders(customerId);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Customer all orders fetched successfully", orders);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

}
