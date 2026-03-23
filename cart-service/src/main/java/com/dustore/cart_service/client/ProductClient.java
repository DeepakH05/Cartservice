package com.dustore.cart_service.client;

import com.dustore.cart_service.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public Product getProduct(Long id) {
        String url = "http://localhost:8085/api/products/" + id;
        return restTemplate.getForObject(url, Product.class);
    }
}