package com.jforce.productmanagement.controller;

import com.jforce.productmanagement.dto.CartItemDto;
import com.jforce.productmanagement.entity.CartItem;
import com.jforce.productmanagement.service.CartService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<CartItem> addToCart(
            @PathVariable Long userId,
            @Valid @RequestBody CartItemDto cartItemDto) {

        CartItem cartItem =
                cartService.addToCart(userId, cartItemDto);

        return ResponseEntity.ok(cartItem);
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<CartItem> updateCartItem(
            @PathVariable Long cartItemId,
            @RequestParam int quantity) {

        CartItem cartItem =
                cartService.updateCartItem(
                        cartItemId,
                        quantity
                );

        return ResponseEntity.ok(cartItem);
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<String> removeCartItem(
            @PathVariable Long cartItemId) {

        cartService.removeCartItem(cartItemId);

        return ResponseEntity.ok(
                "Cart item removed successfully"
        );
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<java.util.List<CartItem>> getCart(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                cartService.getCartItems(userId)
        );
    }
}