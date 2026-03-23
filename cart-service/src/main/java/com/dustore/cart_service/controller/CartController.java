package com.dustore.cart_service.controller;

import com.dustore.cart_service.model.CartItem;
import com.dustore.cart_service.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Get all cart items
    @GetMapping
    public List<CartItem> getCartItems() {
        return cartService.getAllItems();
    }

    // ✅ Support existing frontend flow
    @PostMapping("/add/{productId}")
public CartItem addToCart(@PathVariable Long productId) {
    return cartService.addToCart(productId);
}

    // Remove item
    @DeleteMapping("/{id}")
    public void removeItem(@PathVariable Long id) {
        cartService.removeItem(id);
    }
}