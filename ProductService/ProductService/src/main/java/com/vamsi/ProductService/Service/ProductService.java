package com.vamsi.ProductService.Service;

//
import com.vamsi.ProductService.Model.Category;
import com.vamsi.ProductService.Model.Product;
import com.vamsi.ProductService.Repository.CategoryRepository;
import com.vamsi.ProductService.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    public ProductService(ProductRepository productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    public Product save(Product p) {
        if (p.getCategory() != null && p.getCategory().getName() != null) {
            Category cat = categoryRepo.findByNameIgnoreCase(p.getCategory().getName())
                    .orElseGet(() -> categoryRepo.save(p.getCategory()));
            p.setCategory(cat);
        }
        return productRepo.save(p);
    }

    public List<Product> listAll() {
        return productRepo.findAll();
    }

    public Product getById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public List<Product> search(String q) {
        return productRepo.findByNameContainingIgnoreCase(q);
    }

    public void updateStock(Long id, Integer newStock) {
        Product p = productRepo.findById(id).orElseThrow();
        p.setStock(newStock);
        productRepo.save(p);
    }
}