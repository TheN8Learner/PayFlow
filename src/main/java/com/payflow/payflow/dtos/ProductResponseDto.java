package com.payflow.payflow.dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ProductResponseDto {

    private long id;
    private String name;
    private double price;
    private String devise;
    private boolean available;
}
