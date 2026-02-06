package com.sourav.springecom.repo;

import com.sourav.springecom.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order , Integer> {
    public Optional<Order> findByOrderId(String orderId);
}
