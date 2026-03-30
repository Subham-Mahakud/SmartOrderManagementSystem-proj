package com.oms.service;

import java.util.List;

import com.oms.dto.CustomerInsertDto;
import com.oms.entity.Customer;

public interface CustomerService {

	Customer insertCustomer(CustomerInsertDto customer);

	Customer getCustomerById(Long id);

	List<Customer> getAllCustomer();

	void deleteCustomerById(Long id);

}
