package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private final OrderService orderService;
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    //Autowired to enable automatic dependency injection
    @Autowired
    public OrderController(OrderService orderService,
                           ShoppingCartService shoppingCartService,
                           UserService userService) {

        this.orderService = orderService;
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    //Post mapping to create the checkout
    //PreAuthorize "isAuthenticated" to allow any logged in user to be able to checkout
    @PostMapping("/checkout")
    @PreAuthorize("isAuthenticated()")
    public Order checkout(Principal principal, @RequestBody Order order) {

        String userName = principal.getName();

        User user = userService.getByUserName(userName);

        int userId = user.getId();

        return orderService.checkout(userId, order);
    }
}