package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.db.Customer;
import com.programacion.distribuida.customers.db.PurchaseOrder;
import com.programacion.distribuida.customers.dto.CustomerDto;
import com.programacion.distribuida.customers.dto.PurchaseOrderDto;
import com.programacion.distribuida.customers.repo.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(value = "/customers", produces = MediaType.APPLICATION_JSON_VALUE)
@Transactional
@AllArgsConstructor
public class CustomerRestController {

    final CustomerRepository customerRepository;

    @GetMapping
    public List<CustomerDto> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(it ->{
                    var purchaseOrders = it.getPurchaseOrders().stream().map(it2->{
                        return PurchaseOrderDto.builder()
                                .id(it2.getId())
                                .placedOn(it2.getPlacedOn())
                                .deliverdOn(it2.getDeliverdOn())
                                .status(it2.getStatus())
                                .total(it2.getTotal())
                                .build();
                    }).toList();
                    return CustomerDto.builder()
                            .id(it.getId())
                            .name(it.getName())
                            .email(it.getEmail())
                            .purchaseOrders(purchaseOrders)
                            .build();
                }).toList();
    }
}
