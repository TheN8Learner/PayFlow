package com.payflow.payflow.dtos;

import com.payflow.payflow.model.Product;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderRequestDto {

    @NotNull(message = "customerId is required")
    private Long customerId;
    @NotEmpty.List({})
    private List<Long> productList;
}
