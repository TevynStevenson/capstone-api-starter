package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Order;
import org.yearup.models.OrderLineItem;
import org.yearup.models.ShoppingCart;
import org.springframework.data.domain.*;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.OrderRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class OrderService {

    //Initialize classes needed for Service to work
    //In order to run , will need to reference orderRepository and shoppingCartService
    private final OrderRepository orderRepository;
    private final ShoppingCartService shoppingCartService;

    //Generate the constructor for the OrderService
    public OrderService(OrderRepository orderRepository,
                        ShoppingCartService shoppingCartService) {
        this.orderRepository = orderRepository;
        this.shoppingCartService = shoppingCartService;
    }

    //@Transactional to wrap method into a database transaction
    //Checkout method will need to check users cart, verify if it has at least 1 item, and print the order after
    @Transactional
    public Order checkout(int userId, Order order) {

        // Get the user's shopping cart
        ShoppingCart cart = shoppingCartService.getByUserId(userId).getBody();

        // Check if cart is empty
        if (cart == null || cart.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot checkout with an empty shopping cart");
        }

        // Set order information
        order.setUserId(userId);
        order.setDate(LocalDateTime.now());

        //Shipping amount cannot be null
        //Add if statement to prevent 500 error
        if (order.getShippingAmount() == null) {
            order.setShippingAmount(java.math.BigDecimal.ZERO);
        }

        // Initialize line items
        order.setLineItems(new ArrayList<>());

        // Convert shopping cart items into order line items
        for (ShoppingCartItem cartItem : cart.getItems().values()) {

            OrderLineItem lineItem = new OrderLineItem();

            lineItem.setProductId(cartItem.getProductId());
            lineItem.setSalesPrice(cartItem.getProduct().getPrice());
            lineItem.setQuantity(cartItem.getQuantity());
            lineItem.setDiscount(cartItem.getDiscountPercent());

            // Add line item and establish relationship
            order.addLineItem(lineItem);
        }

        // Save order and line items
        Order savedOrder = orderRepository.save(order);

        // Clear shopping cart
        shoppingCartService.deleteCart(userId);

        return savedOrder;
    }
}