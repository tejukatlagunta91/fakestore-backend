package com.hcl.fakestorebackend.controller;

import com.hcl.fakestorebackend.client.FakeStoreClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fakestore")
public class FakeStoreController {

    private final FakeStoreClient fakeStoreClient;

    public FakeStoreController(FakeStoreClient fakeStoreClient) {
        this.fakeStoreClient = fakeStoreClient;
    }

    @GetMapping("/products")
    public ResponseEntity<Object> getAllProducts() {

        Object products = fakeStoreClient.getAllProducts();

        return ResponseEntity.ok(products);
    }
    @GetMapping("/products/{id}")
    public ResponseEntity<Object> getProductById(@PathVariable Long id) {
        Object product = fakeStoreClient.getProductById(id);
        return ResponseEntity.ok(product);
    }
    @GetMapping("/products/categories")
    public ResponseEntity<Object> getAllCategories() {
        Object categories = fakeStoreClient.getAllCategories();
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/products/category/{category}")
    public ResponseEntity<Object> getProductsByCategory(
            @PathVariable String category) {

        Object products = fakeStoreClient.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }
    @PostMapping("/products")
    public ResponseEntity<Object> addProduct(@RequestBody Object product) {
        Object response = fakeStoreClient.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/products/{id}")
    public ResponseEntity<Object> updateProduct(
            @PathVariable Long id,
            @RequestBody Object product) {

        Object response = fakeStoreClient.updateProduct(id, product);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable Long id) {
        Object response = fakeStoreClient.deleteProduct(id);
        return ResponseEntity.ok(response);
    }
}