package com.oms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oms.dto.CustomerInsertDto;
import com.oms.entity.Customer;
import com.oms.reponse.ResponseMessage;
import com.oms.service.CustomerService;
import com.oms.utility.Status;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	// Create a customer
	@PostMapping
	public ResponseEntity<ResponseMessage> registerCustomer(@Valid @RequestBody CustomerInsertDto customer) {

		Customer insertCustomer = customerService.insertCustomer(customer);

		ResponseMessage message = new ResponseMessage(HttpStatus.CREATED.value(), Status.SUCCESS.name(),
				"Customer registered successfully", insertCustomer);
		return ResponseEntity.status(HttpStatus.CREATED).body(message);
	}

	// Get customer by ID
	@GetMapping("/{id}")
	public ResponseEntity<ResponseMessage> getCustomerById(@PathVariable Long id) {

		Customer customerById = customerService.getCustomerById(id);

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"Customer fetched successfully", customerById);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

	// Get all customers
	@GetMapping
	public ResponseEntity<ResponseMessage> getCustomers() {

		List<Customer> customerList = customerService.getAllCustomer();

		ResponseMessage message = new ResponseMessage(HttpStatus.OK.value(), Status.SUCCESS.name(),
				"All customers fetched successfully", customerList);
		return ResponseEntity.status(HttpStatus.OK).body(message);
	}

	// Delete customer
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

		customerService.deleteCustomerById(id);

		return ResponseEntity.noContent().build();
	}

}
