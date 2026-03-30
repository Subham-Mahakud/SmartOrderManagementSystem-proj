package com.oms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oms.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
