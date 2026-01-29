package com.programacion.distribuida.customers.dto;

import com.programacion.distribuida.customers.db.PurchaseOrder;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter @Builder
public class CustomerDto {

    private int id;

    private String name;

    private String email;

    private List<PurchaseOrderDto> purchaseOrders;
}
