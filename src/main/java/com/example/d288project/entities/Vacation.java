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
@Table(name="vacations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vacation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="vacation_id")
    private Long id;
    @Column(name="vacation_title", nullable = false)
    private String vacationTitle;
    @Column(name="description")
    private String description;
    @Column(name="travel_fare_price", nullable = false)
    private BigDecimal travelPrice;
    @Column(name="image_url")
    private String imageUrl;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="create_date")
    private Date createDate;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_update")
    private Date lastUpdate;
    @OneToMany(mappedBy = "vacation", cascade = CascadeType.ALL)
    @JsonIgnore
    private Set<Excursion> excursions = new HashSet<>();
}
