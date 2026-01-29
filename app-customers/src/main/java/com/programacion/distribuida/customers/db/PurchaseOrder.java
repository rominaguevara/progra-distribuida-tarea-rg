package com.programacion.distribuida.customers.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="purchase_orders")
@Getter
@Setter
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "placed_on"  )
    private LocalDate placedOn;

    @Column(name="delivered_on")
    private LocalDate deliverdOn;

    private BigDecimal total;

    private Integer status;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

}
