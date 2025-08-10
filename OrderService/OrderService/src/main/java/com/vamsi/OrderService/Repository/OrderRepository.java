package com.vamsi.OrderService.Repository;

//import com.example.order.entity.Order;
import com.vamsi.OrderService.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {}