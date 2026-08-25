package com.jforce.productmanagement.controller;

import com.jforce.productmanagement.dto.CartItemDto;
import com.jforce.productmanagement.dto.UserDto;
import com.jforce.productmanagement.entity.CartItem;
import com.jforce.productmanagement.entity.Order;
import com.jforce.productmanagement.entity.Product;
import com.jforce.productmanagement.entity.User;
import com.jforce.productmanagement.service.CartService;
import com.jforce.productmanagement.service.OrderService;
import com.jforce.productmanagement.service.ProductService;
import com.jforce.productmanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WebController {

    private final UserService userService;
    private final ProductService productService;
    private final CartService cartService;
    private final OrderService orderService;

    public WebController(
            UserService userService,
            ProductService productService,
            CartService cartService,
            OrderService orderService) {

        this.userService = userService;
        this.productService = productService;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ---------------- REGISTER ----------------

    @GetMapping("/register")
    public String registerPage(Model model) {

        model.addAttribute("userDto", new UserDto());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute UserDto userDto) {

        userService.registerUser(userDto);

        return "redirect:/login";
    }

    // ---------------- LOGIN ----------------

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        try {

            User user = userService.login(email, password);

            session.setAttribute("user", user);

            return "redirect:/products";

        } catch (RuntimeException exception) {

            model.addAttribute(
                    "error",
                    exception.getMessage()
            );

            return "login";
        }
    }

    // ---------------- PRODUCTS ----------------

    @GetMapping("/products")
    public String products(
            Model model,
            HttpSession session) {

        User user =
                (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<Product> products =
                productService.getEnabledProducts();

        model.addAttribute("products", products);
        model.addAttribute("user", user);

        return "products";
    }

    // ---------------- CART ----------------

    @PostMapping("/cart/add")
    public String addToCart(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {

        CartItemDto cartItemDto = new CartItemDto();

        cartItemDto.setProductId(productId);
        cartItemDto.setQuantity(quantity);

        cartService.addToCart(
                userId,
                cartItemDto
        );

        return "redirect:/cart/" + userId;
    }

    @GetMapping("/cart/{userId}")
    public String cart(
            @PathVariable Long userId,
            Model model,
            HttpSession session) {

        User user =
                (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        List<CartItem> cartItems =
                cartService.getCartItems(userId);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("user", user);

        return "cart";
    }

    @PostMapping("/cart/update")
    public String updateCart(
            @RequestParam Long cartItemId,
            @RequestParam int quantity,
            HttpSession session) {

        cartService.updateCartItem(
                cartItemId,
                quantity
        );

        User user =
                (User) session.getAttribute("user");

        return "redirect:/cart/" + user.getId();
    }

    @PostMapping("/cart/remove")
    public String removeCart(
            @RequestParam Long cartItemId,
            HttpSession session) {

        cartService.removeCartItem(cartItemId);

        User user =
                (User) session.getAttribute("user");

        return "redirect:/cart/" + user.getId();
    }

    // ---------------- ORDER ----------------

    @PostMapping("/orders/place")
    public String placeOrder(
            @RequestParam Long userId,
            Model model) {

        Order order =
                orderService.placeOrder(userId);

        model.addAttribute("order", order);

        return "order-success";
    }
    
    @GetMapping("/admin")
    public String adminPage() {
        return "admin";
    }

    @GetMapping("/admin/products")
    public String adminProductsPage() {
        return "admin-products";
    }
}