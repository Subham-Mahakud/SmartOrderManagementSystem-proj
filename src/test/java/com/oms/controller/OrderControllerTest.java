package com.oms.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.oms.dto.OrderItemRequestDTO;
import com.oms.dto.OrderRequestDTO;
import com.oms.dto.OrderResponseDTO;
import com.oms.serviceimpl.OrderServiceImpl;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private OrderServiceImpl orderServiceImpl;

	@Test
	void shouldOrderPlaced() throws Exception {

		OrderRequestDTO orderRequestDTO = new OrderRequestDTO(101L, List.of(new OrderItemRequestDTO(1L, 5)));
		
		OrderResponseDTO orderResponseDTO=new OrderResponseDTO();
		orderResponseDTO.setOrderId(1L);
		orderResponseDTO.setCustomerName("Rushel");
		
		when(orderServiceImpl.placeAnOrder(any(OrderRequestDTO.class))).thenReturn(orderResponseDTO);
		
		mockMvc.perform(post("/api/v1/orders").contentType(MediaType.APPLICATION_JSON)
				.content(new ObjectMapper().writeValueAsString(orderRequestDTO))
				.accept(MediaType.APPLICATION_JSON))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.data.orderId").value(1L))
		.andExpect(jsonPath("$.data.customerName").value("Rushel"));
		
	}
}
