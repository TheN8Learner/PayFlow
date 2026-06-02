package com.payflow.payflow.dtos;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomerResponseDto {

    private  long id;
    private String firstName;
    private String lastName;
    private String email;
}
