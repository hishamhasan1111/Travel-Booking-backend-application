package com.example.d288project.services;

import com.example.d288project.entities.Cart;
import com.example.d288project.entities.CartItem;
import com.example.d288project.entities.Customer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
public class Purchase {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> carItems;

}
