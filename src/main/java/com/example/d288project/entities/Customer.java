package com.example.d288project.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor

public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Long id;
    @NotBlank(message = "First name is required")
    @Size(max = 255, message = "First name cannot exceed 255 characters")
    @Column(name="customer_first_name", nullable = false)
    private String firstName;
    @NotBlank(message = "Last name is required")
    @Size(max = 255, message = "Last name cannot exceed 255 characters")
    @Column(name="customer_last_name", nullable = false)
    private String lastName;
    @NotBlank(message = "Address is required")
    @Column(name="address", nullable = false)
    private String address;
    @NotBlank(message = "Postal Code is required")
    @Size(max = 255)
    @Column(name="postal_code", nullable = false)
    private String postal_code;
    @NotBlank(message = "Phone is required")
    @Size(max = 255)
    @Column(name="phone", nullable = false)
    private String phone;
    @CreationTimestamp
    @Column(name="create_date")
    private Date create_date;
    @UpdateTimestamp
    @Column(name="last_update")
    private Date last_update;
    @NotNull(message = "Division is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="division_id")
    private Division division;
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    //@JsonIgnore
    private Set<Cart> carts = new HashSet<>();
}
