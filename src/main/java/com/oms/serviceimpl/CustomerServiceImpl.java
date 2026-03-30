package com.oms.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.oms.dto.CustomerInsertDto;
import com.oms.entity.Customer;
import com.oms.exception.ResourceNotFoundException;
import com.oms.repository.CustomerRepository;
import com.oms.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepository;

	@Override
	public Customer insertCustomer(CustomerInsertDto customerDto) {

		Customer customer = new Customer();

		customer.setFullName(customerDto.getFullName());
		customer.setEmail(customerDto.getEmail());
		customer.setPhone(customerDto.getPhone());
		customer.setAddress(customerDto.getAddress());

		Customer save = customerRepository.save(customer);
		return save;
	}

	@Override
	@Cacheable(value = "customers", key = "#id")
	public Customer getCustomerById(Long id) {

		Optional<Customer> byId = customerRepository.findById(id);

		return byId.orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

	}

	@Override
	public List<Customer> getAllCustomer() {

		List<Customer> all = customerRepository.findAll();
		return all;

	}

	@Override
	@CacheEvict(value = "customers", key = "#id")
	public void deleteCustomerById(Long id) {
		
		Customer customer = customerRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Customer not found with id: " + id));
		
		customerRepository.delete(customer);
	}

}
