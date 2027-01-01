package org.example.ecommerce.Product;

import org.example.ecommerce.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    @Override
    public List<Product> findAll(){
        return productRepository.findAll();
    }
    @Override
    public Product addProduct(Product product){
        return productRepository.save(product);
    }
    @Override
    public Product findById(long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No product found with id " + id));
    }






}
