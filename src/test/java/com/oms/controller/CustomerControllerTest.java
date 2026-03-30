package com.oms.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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
import com.oms.dto.CustomerInsertDto;
import com.oms.entity.Customer;
import com.oms.serviceimpl.CustomerServiceImpl;

@WebMvcTest(CustomerController.class)
public class CustomerControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private CustomerServiceImpl customerServiceImpl;

	@Test
	void shouldRegisterCustomer() throws Exception {

		CustomerInsertDto customerInsertDto = new CustomerInsertDto("Allen", "allen@gmail.com", "9876543210", "HYD");

		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");

		when(customerServiceImpl.insertCustomer(any(CustomerInsertDto.class))).thenReturn(customer);

		mockMvc.perform(post("/api/v1/customers").contentType(MediaType.APPLICATION_JSON)
				.content(new ObjectMapper().writeValueAsString(customerInsertDto)).accept(MediaType.APPLICATION_JSON))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.data.fullName").value("Allen"))
				.andExpect(jsonPath("$.data.customerId").value(1L));

	}

	@Test
	void shouldGetAllUser() throws Exception {

		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");

		List<Customer> list = List.of(customer);

		when(customerServiceImpl.getAllCustomer()).thenReturn(list);

		mockMvc.perform(get("/api/v1/customers"))
		.andExpect(status().isOk());
	}

	@Test
	void shouldReturnUserById() throws Exception {
		
		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");
		
		when(customerServiceImpl.getCustomerById(1L)).thenReturn(customer);
		
		mockMvc.perform(get("/api/v1/customers/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.data.customerId").value(1L))
		.andExpect(jsonPath("$.data.fullName").value("Allen"));
	}
}
