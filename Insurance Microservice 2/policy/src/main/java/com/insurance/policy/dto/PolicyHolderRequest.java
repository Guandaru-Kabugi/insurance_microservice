package com.insurance.policy.dto;

import com.insurance.policy.model.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;


@Data
public class PolicyHolderRequest {

    @NotBlank
    private Policy policy;

    @NotBlank
    private HolderType holderType;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;
    private String email;

    @NotBlank
    private String phoneNumber;

    @NotBlank
    private LocalDate dateOfBirth;

    @NotBlank
    private String gender;

    @NotBlank
    private String nationalId;

    private Address address;

    @NotBlank
    private RelationshipType relationship;

    @NotNull
    private LocalDate enrollmentDate;

    @NotNull
    private LocalDate terminationDate;

    @NotBlank
    private HolderStatus status;
}
