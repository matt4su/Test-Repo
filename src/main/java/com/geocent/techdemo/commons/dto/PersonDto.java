package com.geocent.techdemo.commons.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
public class PersonDto {

    private Long id;

    @NotBlank(message = "First Name must not be empty.")
    @Size(max = 50, message = "Must be less than 50 characters")
    String firstName;

    @NotBlank(message = "Last Name must not be empty.")
    @Size(max = 50, message = "Must be less than 50 characters")
    private String lastName;

    @NotBlank(message = "Email must not be empty.")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Must be a valid email: 'user@test.com'")
    private String email;

    @NotBlank(message = "Password must not be empty.")
    private String password;

    @NotBlank(message = "Username must not be empty.")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]{3,15}$", message = "Username must be between 3-15 lowercase letters or numbers.Special characters allowed: '_', '-' or '.'")
    private String username;

    private RoleDto role;

    private Boolean active;

}
