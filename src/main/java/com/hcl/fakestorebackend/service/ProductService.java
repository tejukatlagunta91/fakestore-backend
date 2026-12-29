
package com.hcl.fakestorebackend.service;

import com.hcl.fakestorebackend.exception.ResourceNotFoundException;
import com.hcl.fakestorebackend.model.Product;
import com.hcl.fakestorebackend.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // CREATE - Add a new product
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    // GET ALL - Retrieve all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET BY ID - Retrieve a product using its ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with ID: " + id
                        ));
    }

    // UPDATE - Update an existing product
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with ID: " + id
                        ));
        existingProduct.setTitle(updatedProduct.getTitle());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setImage(updatedProduct.getImage());

        return productRepository.save(existingProduct);
    }

    // DELETE - Delete a product using its ID
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Product not found with ID: " + id
            );
        }

        productRepository.deleteById(id);
    }
    public Page<Product> getAllProductsPaginated(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
}

