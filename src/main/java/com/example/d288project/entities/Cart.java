package com.example.d288project.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="carts")
@Getter
@Setter
@NoArgsConstructor

public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cart_id")
    private Long id;
    @Column(name="order_tracking_number")
    private String orderTrackingNumber;
    @NotNull(message = "Package price is required")
    @DecimalMin(value="0.0", inclusive = true, message = "Package price can not be negative!")
    @Column(name="package_price", nullable = false)
    private BigDecimal package_price;
    @NotNull(message = "Party size is required")
    @Min(value = 1, message = "Party size must be at least 1!")
    @Column(name="party_size", nullable = false)
    private int party_size;
    @NotNull(message = "Status is required!")
    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private StatusType status;
    @CreationTimestamp
    @Column(name="create_date")
    private Date create_date;
    @UpdateTimestamp
    @Column(name="last_update")
    private Date last_update;
    @NotNull(message = "Customer is required!")
    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;
    @Valid
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    private Set<CartItem> cartItem = new HashSet<>();

    public void add(CartItem cartItem) {

    }
}
