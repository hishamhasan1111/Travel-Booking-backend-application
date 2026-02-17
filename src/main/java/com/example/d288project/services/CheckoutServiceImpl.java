package com.example.d288project.services;


import com.example.d288project.dao.CartRepo;
import com.example.d288project.entities.Cart;
import com.example.d288project.entities.CartItem;
import com.example.d288project.entities.Customer;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    private final CartRepo cartRepo;

    public CheckoutServiceImpl(CartRepo cartRepo){
        this.cartRepo = cartRepo;
    }



    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Customer customer = purchase.getCustomer();
        Cart cart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        String trackingNumber = UUID.randomUUID().toString();
        cart.setOrderTrackingNumber(trackingNumber);
        cart.setCustomer(customer);

        if(cartItems != null){
            for(CartItem item : cartItems){
                item.setCart(cart);
            }
            cart.setCartItems(cartItems);
        }

        cartRepo.save(cart);



        return new PurchaseResponse(trackingNumber);
    }
}
