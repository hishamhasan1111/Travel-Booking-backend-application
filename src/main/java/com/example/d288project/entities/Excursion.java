package com.example.d288project.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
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
@Table(name="excursions")
@Getter
@Setter
@NoArgsConstructor

public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="excursion_id")
    private Long id;
    @Column(name="excursion_title", nullable = false)
    private String excursion_title;
    @Column(name="excursion_price", nullable = false)
    private BigDecimal excursion_price;
    @Column(name="image_url")
    private String image_URL;
    @CreationTimestamp
    @Column(name="create_date")
    private Date create_date;
    @UpdateTimestamp
    @Column(name="last_update")
    private Date last_update;
    @ManyToOne
    @JoinColumn(name="vacation_id")
    private Vacation vacation;
    @ManyToMany(mappedBy = "excursions")
    //@JsonIgnore
    private Set<CartItem> cartitems = new HashSet<>();
}

