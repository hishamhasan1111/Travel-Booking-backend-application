package com.example.d288project.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Long id;
    @Column(name="customer_first_name", nullable = false)
    private String firstName;
    @Column(name="customer_last_name", nullable = false)
    private String lastName;
    @Column(name="address", nullable = false)
    private String address;
    @Column(name="postal_code", nullable = false)
    private String postalCode;
    @Column(name="phone", nullable = false)
    private String phone;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="create_date")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_update")
    private Date lastUpdate;
    @ManyToOne
    @JoinColumn(name="division_id")
    private Division division;
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Cart> carts = new HashSet<>();
}
