package com.dustore.cart_service.service;

import com.dustore.cart_service.client.ProductClient;
import com.dustore.cart_service.model.CartItem;
import com.dustore.cart_service.model.Product;
import com.dustore.cart_service.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductClient productClient;

    public CartService(CartRepository cartRepository, ProductClient productClient) {
        this.cartRepository = cartRepository;
        this.productClient = productClient;
    }

    public CartItem addToCart(Long productId) {

        // 🔹 Call product-service
        Product product = productClient.getProduct(productId);

        CartItem item = new CartItem();
        item.setProductId(product.getId());
        item.setName(product.getName());
        item.setPrice(product.getPrice());
        item.setImage(product.getImage());
        item.setQuantity(1);

        return cartRepository.save(item);
    }

    public List<CartItem> getAllItems() {
        return cartRepository.findAll();
    }

    public void removeItem(Long id) {
        cartRepository.deleteById(id);
    }
}