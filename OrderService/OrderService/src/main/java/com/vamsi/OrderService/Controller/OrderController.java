package com.vamsi.OrderService.Controller;

import com.vamsi.OrderService.Model.Order;
import com.vamsi.OrderService.Service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService){ this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order){
        try{
            Order saved = orderService.placeOrder(order);
            return ResponseEntity.ok(saved);
        } catch(RuntimeException ex){
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
