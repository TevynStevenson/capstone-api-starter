package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

// convert this class to a REST controller
// only logged in users should have access to these actions
@RestController
@PreAuthorize("isAuthenticated()")
@RequestMapping("cart")
@CrossOrigin("*")
public class ShoppingCartController {
    // a shopping cart controller depends on the service layer
    private ShoppingCartService shoppingCartService;
    private UserService userService;

    @Autowired
    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    // each method in this controller requires a Principal object as a parameter
    @GetMapping("")
    public ShoppingCart getCart(Principal principal) {
        // get the currently logged in username
        String userName = principal.getName();
        // find database user by username
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        // use the shoppingCartService to get all items in the cart and return the cart
        return shoppingCartService.getByUserId(userId).getBody();
    }

    // add a POST method to add a product to the cart - the url should be
    // https://localhost:8080/cart/products/15  (15 is the productId to be added)
    // return the updated cart with status 201 Created

    //is Authenticated, to make sure any logged in user can add to cart
    @PostMapping("/products/{productId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ShoppingCart> addProductToCart(
            Principal principal,
            @PathVariable int productId) {
        //Principal to verify the authenticated user
        //Gets username of whoever is logged into database
        String userName = principal.getName();

        //Find the user in the database that the principal goes with
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        //Call to shoppingCartService
        ShoppingCart shoppingCart = shoppingCartService.addProductToCart(userId, productId);

        //Return the response entity
        //.status (HttpStatus) returns status 201
        //.body includes the shopping cart in the response
        return ResponseEntity.status(HttpStatus.CREATED).body(shoppingCart);
    }


    //is Authenticated, to make sure any logged in user can update cart
    @PutMapping("/products/{productId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ShoppingCart> updateProductInCart(
            Principal principal,
            @PathVariable int productId,
            @RequestBody ShoppingCartItem shoppingCartItem)
    {
        //Principal to verify the authenticated user
        //Gets username of whoever is logged into database
        String userName = principal.getName();

        //Find the user in the database that the principal goes with
        User user = userService.getByUserName(userName);

        // Get the user ID
        int userId = user.getId();

        // Update the product quantity
        ShoppingCart shoppingCart = shoppingCartService.updateProductInCart(
                userId, productId, shoppingCartItem.getQuantity());

        // Return the updated cart with HTTP 200 OK
        return ResponseEntity.ok(shoppingCart);
    }



    // add a DELETE method to clear all products from the current users cart
    // https://localhost:8080/cart  - return the (now empty) cart so the front end can refresh it (200 OK)

    //is Authenticated, to make sure any logged in user can delete from cart
    @DeleteMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ShoppingCart> deleteCart(Principal principal) {
        //Get the user you want to delete cart from
        String userName = principal.getName();

        //Find the user matching the principal
        User user = userService.getByUserName(userName);

        //Get the userId
        int userId = user.getId();

        //Clear the users shopping cart
        ShoppingCart shoppingCart = shoppingCartService.deleteCart(userId);

        //Return the response entity
        //200 ok status message
        return ResponseEntity.ok(shoppingCart);
    }
}
