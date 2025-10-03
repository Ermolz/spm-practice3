package com.example.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {


    @Email
    @NotBlank
    @Size(max = 255)
    private String email;


    @Size(max = 100)
    private String firstName;


    @Size(max = 100)
    private String lastName;
}