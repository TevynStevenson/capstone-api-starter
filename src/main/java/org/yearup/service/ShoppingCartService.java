package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService {
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    //Wrap in ResponseEntity to be able to build shopping cart response
    public ResponseEntity<ShoppingCart> getByUserId(int userId) {
        // Load the user's cart rows
        List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);

        // Create a new shopping cart
        ShoppingCart shoppingCart = new ShoppingCart();

        // Loop through each cart item
        for (CartItem cartItem : cartItems) {
            // Look up the product
            Product product = productService.getById(cartItem.getProductId());

            // Create a shopping cart item
            ShoppingCartItem item = new ShoppingCartItem();

            // Set the product and quantity
            item.setProduct(product);
            item.setQuantity(cartItem.getQuantity());

            // Add the item to the shopping cart
            shoppingCart.add(item);
        }

        //ResponseEntity.ok for a 200 status message if completed
        return ResponseEntity.ok(shoppingCart);
    }
    // add additional methods here

    public ShoppingCart addProductToCart(int userId, int productId) {

        //Make sure the product exist in the database
        //If not throw response error message
        Product product = productService.getById(productId);
        if(product == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
        }

        // Check if the product is already in the user's cart
        CartItem cartItem = shoppingCartRepository
                .findByUserIdAndProductId(userId, productId);

        //Add if statement to check if the cart is empty before adding
        if (cartItem == null) {
            // Create a new cart item
            cartItem = new CartItem();
            cartItem.setUserId(userId);
            cartItem.setProductId(productId);
            cartItem.setQuantity(1);
        } else {
            // Increase quantity if product already exists
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        }

        // Save the cart item
        shoppingCartRepository.save(cartItem);

        // Return the updated shopping cart
        return getByUserId(userId).getBody();
    }

    public ShoppingCart updateProductInCart(int userId, int productId, int quantity) {
        // Find the existing cart item
        CartItem cartItem =
                shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        //Add if statement for if the product is not in the cart
        if(cartItem == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not in cart found");
        }

        //Add if statement to make sure the quantity for the updated product is above 0
        if(quantity <= 0){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be greater than 0");
        }

        // Update the quantity
        cartItem.setQuantity(quantity);

        // Save the updated cart item
        shoppingCartRepository.save(cartItem);

        // Return the updated shopping cart
        return getByUserId(userId).getBody();
    }

    @Transactional
    public ShoppingCart deleteCart(int userId) {

        //Delete all cart items
        shoppingCartRepository.deleteByUserId(userId);

        //Return the empty cart
        return getByUserId(userId).getBody();
    }
}