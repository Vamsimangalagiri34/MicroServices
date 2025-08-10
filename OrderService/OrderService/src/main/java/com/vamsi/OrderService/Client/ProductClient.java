package com.vamsi.OrderService.Client;

import com.vamsi.OrderService.Model.Order;
import com.vamsi.OrderService.Model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@FeignClient(name = "PRODUCT-SERVICE")
public interface ProductClient {
    @GetMapping("/api/products/{id}")
    Map<String, Object> getProduct(@PathVariable("id") Long id);

    @PutMapping("/api/products/{id}/stock")
    void updateStock(@PathVariable("id") Long id, @RequestParam("newStock") Integer newStock);

    @GetMapping("/api/products")
    List<Order> getOrders();

    @GetMapping("/api/products/{id}")
    Product getById(@PathVariable  Long id);

//    @GetMapping("/api/products/{id}")
}

