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
    @NotNull(message = "Package price is required")
    @DecimalMin(value="0.0", inclusive = true, message = "Package price can not be negative!")
    @Column(name="package_price", nullable = false)
    private BigDecimal packagePrice;
    @NotNull(message = "Party size is required")
    @Min(value = 1, message = "PArty size must be at least 1!")
    @Column(name="party_size", nullable = false)
    private int partySize;
    @NotNull(message = "Status is required!")
    @Enumerated(EnumType.STRING)
    @Column(name="status")
    private StatusType status;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="create_date")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_update")
    private Date lastUpdate;
    @NotNull(message = "Customer is required!")
    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;
    @Valid
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<CartItem> cartItems = new HashSet<>();
}
