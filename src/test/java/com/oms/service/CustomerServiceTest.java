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

import com.oms.dto.CustomerInsertDto;
import com.oms.entity.Customer;
import com.oms.repository.CustomerRepository;
import com.oms.serviceimpl.CustomerServiceImpl;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

	@Mock
	private CustomerRepository customerRepository;

	@InjectMocks
	private CustomerServiceImpl customerServiceImpl;
	
	@Test
	void shouldRegisterCustomer() {

		CustomerInsertDto customerInsertDto = new CustomerInsertDto("Allen", "allen@gmail.com", "9876543210", "HYD");

		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");

		when(customerRepository.save(any(Customer.class))).thenReturn(customer);

		Customer insertCustomer = customerServiceImpl.insertCustomer(customerInsertDto);

		Assertions.assertNotNull(insertCustomer);
		Assertions.assertEquals(insertCustomer.getCustomerId(), 1L);
		Assertions.assertEquals(insertCustomer.getFullName(), "Allen");

		verify(customerRepository).save(any(Customer.class));
	}
	
	@Test
	void shouldGetAllUser() {
		
		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");
		
		List<Customer> list = List.of(customer);
		
		when(customerRepository.findAll()).thenReturn(list);
		
		customerServiceImpl.getAllCustomer();
		
		verify(customerRepository).findAll();
	}
	
	@Test
	void shouldReturnUserByIdWhenExists()
	{
		Customer customer = new Customer();
		customer.setCustomerId(1L);
		customer.setFullName("Allen");
		customer.setEmail("allen@gmail.com");
		customer.setPhone("9876543210");
		customer.setAddress("HYD");
		
		when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
		
		Customer result = customerServiceImpl.getCustomerById(1L);
		
		Assertions.assertNotNull(result);
		Assertions.assertEquals(result.getCustomerId(), 1L);
		
		verify(customerRepository).findById(1L);
	}
	
	@Test
	void shouldThrowExceptionWhenNotExists() {
		
		when(customerRepository.findById(1L)).thenReturn(Optional.empty());
		
		Assertions.assertThrows(RuntimeException.class, ()->customerServiceImpl.getCustomerById(1L));
	}
}
