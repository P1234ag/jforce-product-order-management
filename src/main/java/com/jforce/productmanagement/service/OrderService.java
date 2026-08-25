package com.jforce.productmanagement.service;

import com.jforce.productmanagement.entity.Cart;
import com.jforce.productmanagement.entity.CartItem;
import com.jforce.productmanagement.entity.Order;
import com.jforce.productmanagement.entity.OrderItem;
import com.jforce.productmanagement.entity.Product;
import com.jforce.productmanagement.entity.User;
import com.jforce.productmanagement.exception.InsufficientQuantityException;
import com.jforce.productmanagement.exception.ResourceNotFoundException;
import com.jforce.productmanagement.repository.CartItemRepository;
import com.jforce.productmanagement.repository.CartRepository;
import com.jforce.productmanagement.repository.OrderItemRepository;
import com.jforce.productmanagement.repository.OrderRepository;
import com.jforce.productmanagement.repository.ProductRepository;
import com.jforce.productmanagement.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(
            UserRepository userRepository,
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository) {

        this.userRepository = userRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public Order placeOrder(Long userId) {

        // 1. Find user
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User with id " + userId + " not found"
                        ));

        // 2. Find user's cart
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cart not found"
                        ));

        // 3. Get cart items
        List<CartItem> cartItems =
                cartItemRepository.findByCartId(cart.getId());

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // 4. Check inventory
        for (CartItem cartItem : cartItems) {

            Product product = cartItem.getProduct();

            if (!product.isEnabled()) {
                throw new RuntimeException(
                        "Product " + product.getName()
                                + " is disabled"
                );
            }

            if (cartItem.getQuantity() > product.getQuantity()) {

                throw new InsufficientQuantityException(
                        "Insufficient quantity for product "
                                + product.getName()
                );
            }
        }

        // 5. Create order
        Order order = new Order();

        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());

        double totalAmount = 0;

        // Save order first
        order = orderRepository.save(order);

        // 6. Create order items and reduce inventory
        for (CartItem cartItem : cartItems) {

            Product product = cartItem.getProduct();

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItemRepository.save(orderItem);

            double itemTotal =
                    product.getPrice()
                            * cartItem.getQuantity();

            totalAmount = totalAmount + itemTotal;

            // Reduce inventory
            product.setQuantity(
                    product.getQuantity()
                            - cartItem.getQuantity()
            );

            productRepository.save(product);
        }

        // 7. Set total amount
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);

        // 8. Clear cart
        for (CartItem cartItem : cartItems) {
            cartItemRepository.delete(cartItem);
        }

        return order;
    }
}