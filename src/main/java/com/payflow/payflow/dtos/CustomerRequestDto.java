package com.payflow.payflow.dtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CustomerRequestDto {

    @NotBlank(message = "The firstName cant be empty")
    private String firstName;
    @NotBlank(message = "The lastName cant be empty")
    private String lastName;
    @Email(message = "The email must be a valid email format")
    private String email;
}
