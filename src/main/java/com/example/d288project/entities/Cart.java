package com.example.d288project.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cart_id")
    private Long id;
    @Column(name="order_tracking_number")
    private String orderTrackingNumber;
    @Column(name="package_price", nullable = false)
    private BigDecimal packagePrice;
    @Column(name="party_size", nullable = false)
    private int partySize;
    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private StatusType status;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="create_date")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_update")
    private Date lastUpdate;
    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;
    @Column(name="customer_id", insertable = false, updatable = false)
    private Long customerId;
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<CartItem> cartItems = new HashSet<>();
}
