package com.oms.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.oms.dto.CustomerSummaryDTO;
import com.oms.dto.OrderItemRequestDTO;
import com.oms.dto.OrderItemResponseDTO;
import com.oms.dto.OrderRequestDTO;
import com.oms.dto.OrderResponseDTO;
import com.oms.entity.Customer;
import com.oms.entity.Order;
import com.oms.entity.OrderItem;
import com.oms.entity.Product;
import com.oms.exception.ResourceNotFoundException;
import com.oms.repository.CustomerRepository;
import com.oms.repository.OrderRepository;
import com.oms.repository.ProductRepository;
import com.oms.service.OrderService;
import com.oms.utility.OrderStatus;

import jakarta.transaction.Transactional;

@Service
@EnableTransactionManagement
public class OrderServiceImpl implements OrderService {

	@Autowired
	private CustomerRepository customerRepository;
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private ProductRepository productRepository;

	@Override
	@Transactional
	public OrderResponseDTO placeAnOrder(OrderRequestDTO orderRequest) {

		// fetch customer
		Customer customer = customerRepository.findById(orderRequest.getCustomerId()).orElseThrow(
				() -> new ResourceNotFoundException("Customer not found with id: " + orderRequest.getCustomerId()));

		Order order = new Order();
		String orderNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8);
		order.setOrderNumber(orderNumber);
		order.setOrderStatus(OrderStatus.PLACED);
		order.setCustomer(customer);

		double totalAmount = 0;
		List<OrderItem> orderItems = new ArrayList<>();

		for (OrderItemRequestDTO itemDTO : orderRequest.getItems()) {

			Product product = productRepository.findById(itemDTO.getProductId()).orElseThrow(
					() -> new ResourceNotFoundException("Product not found with id: " + itemDTO.getProductId()));

			// check stock
			if (product.getStockQuantity() < itemDTO.getQuantity()) {
				throw new IllegalArgumentException("Insufficient stock for product: " + product.getProductName());
			}

			// update stock
			product.setStockQuantity(product.getStockQuantity() - itemDTO.getQuantity());
			productRepository.save(product);

			OrderItem orderItem = new OrderItem();
			orderItem.setProduct(product);
			orderItem.setQuantity(itemDTO.getQuantity());
			orderItem.setPrice(product.getPrice());

			double subtotal = product.getPrice() * itemDTO.getQuantity();
			orderItem.setSubtotal(subtotal);
			orderItem.setOrder(order);

			totalAmount += subtotal;
			orderItems.add(orderItem);
		}

		order.setOrderItems(orderItems);
		order.setTotalAmount(totalAmount);

		Order save = orderRepository.save(order);

		return mapToResponse(save);
	}

	@Override
	public OrderResponseDTO getOrderById(Long id) {

		Optional<Order> byId = orderRepository.findById(id);

		Order save = byId.orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));

		return mapToResponse(save);

	}

	@Override
	public List<OrderResponseDTO> getCustomerAllOrders(Long id) {

		Customer customer = customerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

		return customer.getOrders().stream().map(order -> mapToResponse(order)).toList();
	}

	private OrderResponseDTO mapToResponse(Order order) {

		OrderResponseDTO dto = new OrderResponseDTO();

		dto.setOrderId(order.getOrderId());
		dto.setOrderNumber(order.getOrderNumber());
		dto.setOrderDate(order.getOrderDate());
		dto.setOrderStatus(order.getOrderStatus());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setCustomerName(order.getCustomer().getFullName());
		dto.setProductNames(order.getOrderItems().stream().map(item -> item.getProduct().getProductName()).toList());

		CustomerSummaryDTO customerDTO = new CustomerSummaryDTO();
		customerDTO.setCustomerId(order.getCustomer().getCustomerId());
		customerDTO.setFullName(order.getCustomer().getFullName());
		customerDTO.setEmail(order.getCustomer().getEmail());

		dto.setCustomer(customerDTO);

		List<OrderItemResponseDTO> items = order.getOrderItems().stream().map(item -> {
			OrderItemResponseDTO itemDTO = new OrderItemResponseDTO();
			itemDTO.setProductId(item.getProduct().getProductId());
			itemDTO.setProductName(item.getProduct().getProductName());
			itemDTO.setPrice(item.getPrice());
			itemDTO.setQuantity(item.getQuantity());
			itemDTO.setSubtotal(item.getSubtotal());
			return itemDTO;
		}).toList();

		dto.setItems(items);

		return dto;
	}

}
