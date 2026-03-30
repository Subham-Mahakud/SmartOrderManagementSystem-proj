package com.oms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oms.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
