package com.example.jdbc_demo.Service;

import com.example.jdbc_demo.Model.Product;
import com.example.jdbc_demo.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        productRepository.save(product);
        // ในสถานการณ์จริง ควรจะดึงข้อมูลที่เพิ่งสร้างกลับมาเพื่อ return id ที่ถูก generate
        return product;
    }

    public Product updateProduct(Long id, Product productDetails) {
        // ตรวจสอบว่ามี product นี้อยู่จริงหรือไม่
        productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        productDetails.setId(id);
        productRepository.update(productDetails);
        return productDetails;
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}