package com.vamsi.OrderService.Controller;

import com.vamsi.OrderService.Client.ProductClient;
import com.vamsi.OrderService.Model.Order;
import com.vamsi.OrderService.Model.Product;
import com.vamsi.OrderService.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService){ this.orderService = orderService; }

    @Autowired
    ProductClient productClient;
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Order order){
        System.out.println("from order service");
        try{
            Order saved = orderService.placeOrder(order);

            return ResponseEntity.ok(saved);
        } catch(RuntimeException ex){
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @GetMapping
    public List<Order> getOrders(){
       return  productClient.getOrders();
    }

    @GetMapping("/{id}")
    public Product getProdById(@PathVariable Long id){
        System.out.println("from order "+id);
        return productClient.getById(id);
    }
}
