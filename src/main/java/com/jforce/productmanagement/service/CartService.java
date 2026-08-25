package com.jforce.productmanagement.service;

import com.jforce.productmanagement.dto.CartItemDto;
import com.jforce.productmanagement.entity.Cart;
import com.jforce.productmanagement.entity.CartItem;
import com.jforce.productmanagement.entity.Product;
import com.jforce.productmanagement.entity.User;
import com.jforce.productmanagement.exception.ResourceNotFoundException;
import com.jforce.productmanagement.exception.InsufficientQuantityException;
import com.jforce.productmanagement.repository.CartItemRepository;
import com.jforce.productmanagement.repository.CartRepository;
import com.jforce.productmanagement.repository.ProductRepository;
import com.jforce.productmanagement.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public CartItem addToCart(Long userId, CartItemDto cartItemDto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id " + userId + " not found"
                        ));

        Product product = productRepository.findById(
                cartItemDto.getProductId()
        ).orElseThrow(() ->
                new ResourceNotFoundException(
                        "Product not found"
                ));

        if (!product.isEnabled()) {
            throw new RuntimeException("Product is disabled");
        }

        if (cartItemDto.getQuantity() > product.getQuantity()) {
            throw new InsufficientQuantityException(
                    "Only " + product.getQuantity()
                            + " items available"
            );
        }

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    Cart newCart = new Cart();
                    newCart.setUser(user);

                    return cartRepository.save(newCart);
                });

        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(
                        cart.getId(),
                        product.getId()
                )
                .orElse(null);

        if (cartItem != null) {

            int newQuantity =
                    cartItem.getQuantity()
                            + cartItemDto.getQuantity();

            if (newQuantity > product.getQuantity()) {
                throw new InsufficientQuantityException(
                        "Not enough product quantity available"
                );
            }

            cartItem.setQuantity(newQuantity);

        } else {

            cartItem = new CartItem();

            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemDto.getQuantity());
        }

        return cartItemRepository.save(cartItem);
    }

    public CartItem updateCartItem(
            Long cartItemId,
            int quantity) {

        CartItem cartItem = cartItemRepository
                .findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart item not found"
                        ));

        Product product = cartItem.getProduct();

        if (quantity > product.getQuantity()) {
            throw new InsufficientQuantityException(
                    "Not enough product quantity available"
            );
        }

        cartItem.setQuantity(quantity);

        return cartItemRepository.save(cartItem);
    }

    public void removeCartItem(Long cartItemId) {

        CartItem cartItem = cartItemRepository
                .findById(cartItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart item not found"
                        ));

        cartItemRepository.delete(cartItem);
    }
    
    public List<CartItem> getCartItems(Long userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart not found for user"
                        ));

        return cartItemRepository.findByCartId(cart.getId());
    }
}