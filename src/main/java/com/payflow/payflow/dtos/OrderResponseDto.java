package com.payflow.payflow.dtos;

import com.payflow.payflow.model.Product;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderResponseDto {

    private long id;
    private double totalAMount;
    private long customerId;
    private String status;
}
