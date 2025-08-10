package com.vamsi.ProductService.Controller;

import com.vamsi.ProductService.Model.Product;
import com.vamsi.ProductService.Service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService){ this.productService = productService; }

    @GetMapping
    public List<Product> list(@RequestParam(value = "q", required = false) String q) {
        if (q != null && !q.isEmpty()) return productService.search(q);
        System.out.println("from product");
        return productService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        System.out.println("from product id"+id);
        Product p = productService.getById(id);
        return p == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PostMapping
    public Product create(@RequestBody Product p) { return productService.save(p); }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product p) {
        Product existing = productService.getById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        p.setId(id);
        return ResponseEntity.ok(productService.save(p));
    }

    @PutMapping("/{id}/stock")
    public ResponseEntity<?> updateStock(@PathVariable Long id, @RequestParam Integer newStock) {
        Product p = productService.getById(id);
        if (p == null) return ResponseEntity.notFound().build();
        productService.updateStock(id, newStock);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Product p = productService.getById(id);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}
