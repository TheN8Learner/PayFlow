package com.payflow.payflow.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductRequestDto {

    @NotBlank(message = "The product name cant be empty")
    private String name;
    @PositiveOrZero(message = "The price must be equal or superior to 0")
    private double price;
}
