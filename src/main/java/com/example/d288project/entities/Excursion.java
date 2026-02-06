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
@Table(name="excursions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Excursion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="excursion_id")
    private Long id;
    @Column(name="excursion_title", nullable = false)
    private String excursionTitle;
    @Column(name="excursion_price", nullable = false)
    private BigDecimal excursionPrice;
    @Column(name="image_url")
    private String imageUrl;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="create_date")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_update")
    private Date lastUpdate;
    @ManyToOne
    @JoinColumn(name="vacation_id")
    private Vacation vacation;
    @Column(name="vacation_id", insertable = false, updatable = false)
    private Long vacationId;
    @ManyToMany(mappedBy = "excursions", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<CartItem> cartItems = new HashSet<>();
}

