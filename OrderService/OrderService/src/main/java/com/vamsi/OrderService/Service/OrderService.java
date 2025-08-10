package com.vamsi.OrderService.Service;

//import com.example.order.client.ProductClient;
//import com.example.order.client.UserClient;
//import com.example.order.entity.Order;
//import com.example.order.entity.OrderItem;
//import com.example.order.repo.OrderRepository;
import com.vamsi.OrderService.Client.ProductClient;
import com.vamsi.OrderService.Client.UserClient;
import com.vamsi.OrderService.Model.Order;
import com.vamsi.OrderService.Model.OrderItem;
import com.vamsi.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    @Autowired
    ProductClient productClient;
    private final UserClient userClient;

    public OrderService(OrderRepository orderRepo, ProductClient productClient, UserClient userClient) {
        this.orderRepo = orderRepo;
        this.userClient = userClient;
    }

    public Order placeOrder(Order order) {
        Map<String, Object> user = userClient.getUser(order.getUserId());
        if (user == null || user.isEmpty()) throw new RuntimeException("User not found: " + order.getUserId());

        double total = 0.0;
        for (OrderItem item : order.getItems()) {
            Map<String, Object> prod = productClient.getProduct(item.getProductId());
            if (prod == null || prod.isEmpty()) throw new RuntimeException("Product not found: " + item.getProductId());

            Number priceNum = (Number) prod.get("price");
            Integer stock = (Integer) prod.get("stock");
            double price = priceNum.doubleValue();
            if (stock == null || stock < item.getQuantity()) throw new RuntimeException("Insufficient stock for product: " + prod.get("name"));

            int newStock = stock - item.getQuantity();
            productClient.updateStock(item.getProductId(), newStock);

            item.setPrice(price);
            total += price * item.getQuantity();
        }

        order.setTotalAmount(total);
        order.setCreatedAt(LocalDateTime.now());
//        productClient
        return orderRepo.save(order);
    }

    public List<Order> getOrders() {
        return  orderRepo.findAll();
    }
}
