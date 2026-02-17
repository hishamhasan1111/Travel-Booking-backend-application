package com.example.d288project.services;

import com.example.d288project.entities.Cart;
import com.example.d288project.entities.CartItem;
import com.example.d288project.entities.Customer;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
public class Purchase {
    @NotNull(message = "Customer is required!")
    @Valid
    private Customer customer;
    @NotNull(message = "Cart is required!")
    @Valid
    private Cart cart;
    @NotNull(message = "Cart items are required!")
    @NotEmpty(message = "Cart items can not be empty")
    @Valid
    private Set<CartItem> cartItems;

}
