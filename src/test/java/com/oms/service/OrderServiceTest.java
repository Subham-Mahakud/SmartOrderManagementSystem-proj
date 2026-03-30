package com.oms.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.oms.dto.OrderItemRequestDTO;
import com.oms.dto.OrderRequestDTO;
import com.oms.dto.OrderResponseDTO;
import com.oms.entity.Customer;
import com.oms.entity.Order;
import com.oms.entity.Product;
import com.oms.repository.CustomerRepository;
import com.oms.repository.OrderRepository;
import com.oms.repository.ProductRepository;
import com.oms.serviceimpl.OrderServiceImpl;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

	@Mock
	private OrderRepository orderRepository;
	
	@Mock
	private CustomerRepository customerRepository;
	
	@Mock
	private ProductRepository productRepository;
	
	@InjectMocks
	private OrderServiceImpl orderServiceImpl;
	
	@Test
	void shouldPlacedOred()
	{
		OrderRequestDTO orderRequestDTO = new OrderRequestDTO(101L, List.of(new OrderItemRequestDTO(1L, 5)));
		
		OrderResponseDTO orderResponseDTO=new OrderResponseDTO();
		orderResponseDTO.setOrderId(1L);
		
		Order order=new Order();
		order.setOrderId(1L);
		
		Customer customer=new Customer();
		customer.setCustomerId(101L);
		customer.setFullName("Rushel");
		order.setCustomer(customer);
		
		Product product=new Product();
		product.setProductId(1L);
		product.setProductName("Laptop");
		product.setCategory("Electronics");
		product.setPrice(57000.0D);
		product.setStockQuantity(50);
		
		when(customerRepository.findById(101L)).thenReturn(Optional.of(customer));
		when(productRepository.findById(1L)).thenReturn(Optional.of(product));
		when(orderRepository.save(any(Order.class)))
        .thenAnswer(invocation -> {
            Order o = invocation.getArgument(0);
            o.setOrderId(1L);
            return o;
        });
		
		OrderResponseDTO placeOrder = orderServiceImpl.placeAnOrder(orderRequestDTO);
		
		Assertions.assertNotNull(placeOrder);
		Assertions.assertEquals(placeOrder.getOrderId(), 1L);
		
		verify(orderRepository).save(any(Order.class));
	}
}
