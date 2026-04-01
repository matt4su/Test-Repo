package com.geocent.techdemo.personservice.domain;

import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class Person implements Serializable {

    private static final long serialVersionUID = 2753439961398901747L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank(message = "First Name must not be empty.")
    @Size(max = 50, message = "Must be less than 50 characters")
    String firstName;

    @NotBlank(message = "Last Name must not be empty.")
    @Size(max = 50, message = "Must be less than 50 characters")
    String lastName;

    @NotBlank(message = "Email must not be empty.")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Must be a valid email: 'user@test.com'")
    String email;

    @NotBlank(message = "Password must not be empty.")
    String password;

    @NotBlank(message = "Username must not be empty.")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]{3,15}$", message = "Username must be between 3-15 lowercase letters or numbers.Special characters allowed: '_', '-' or '.'")
    String username;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "role_id")
    Role role;

    private Boolean active;

}
