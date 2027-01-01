package org.example.ecommerce.Product;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/products")
    public List<Product> viewProducts() {
        List<Product> products = productService.findAll();
        return products;
    }
    @PostMapping(path = "/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product p) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addProduct(p));
    }
}
