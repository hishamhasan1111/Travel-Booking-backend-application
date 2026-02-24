package com.example.d288project.services;


import com.example.d288project.dao.CartRepo;
import com.example.d288project.dao.CustomerRepo;
import com.example.d288project.entities.Cart;
import com.example.d288project.entities.CartItem;
import com.example.d288project.entities.Customer;
import com.example.d288project.entities.StatusType;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

   private final CustomerRepo customerRepo;
    private final CartRepo cartRepo;


    public CheckoutServiceImpl(CustomerRepo customerRepo, CartRepo cartRepo){
        this.customerRepo = customerRepo;
        this.cartRepo = cartRepo;
    }



    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = purchase.getCart();

        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);

        Set<CartItem> cartItems = purchase.getCartItems();
        if(cartItems != null){
            cartItems.forEach(cartItem -> cartItem.setCart(cart));
            cart.setCartItem(cartItems);
        }
        Customer customer = purchase.getCustomer();
        cart.setCustomer(customer);

        /*if(customer.getCarts() == null){
            customer.setCarts(new HashSet<>());
        }
        customer.getCarts().add(cart);*/
        cart.setStatus(StatusType.ordered);
        cartRepo.save(cart);
        return new PurchaseResponse(orderTrackingNumber);
    }
     private String generateOrderTrackingNumber(){
        return UUID.randomUUID().toString();
     }
}
