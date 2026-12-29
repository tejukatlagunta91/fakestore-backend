package com.hcl.fakestorebackend.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FakeStoreClient {

    private final RestClient restClient;

    public FakeStoreClient(
            RestClient.Builder builder,
            @Value("${fakestore.api.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();


    }
    public Object getAllProducts() {

        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(Object.class);
    }
    public Object getProductById(Long id) {

        return restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(Object.class);
    }
    public Object getAllCategories() {
        return restClient.get()
                .uri("/products/categories")
                .retrieve()
                .body(Object.class);
    }
    public Object getProductsByCategory(String category) {
        return restClient.get()
                .uri("/products/category/{category}", category)
                .retrieve()
                .body(Object.class);
    }
    public Object addProduct(Object product) {
        return restClient.post()
                .uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .body(product)
                .retrieve()
                .body(Object.class);
    }
    public Object updateProduct(Long id, Object product) {
        return restClient.put()
                .uri("/products/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(product)
                .retrieve()
                .body(Object.class);
    }
    public Object deleteProduct(Long id) {
        return restClient.delete()
                .uri("/products/{id}", id)
                .retrieve()
                .body(Object.class);
    }
}