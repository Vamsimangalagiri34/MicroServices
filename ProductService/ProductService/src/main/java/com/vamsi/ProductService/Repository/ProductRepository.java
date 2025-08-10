package com.vamsi.ProductService.Repository;


//import com.example.product.entity.Product;
import com.vamsi.ProductService.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
}