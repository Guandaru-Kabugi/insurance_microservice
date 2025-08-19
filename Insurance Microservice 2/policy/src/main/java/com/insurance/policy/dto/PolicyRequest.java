package com.insurance.policy.dto;

import com.insurance.policy.model.PolicyHolder;
import com.insurance.policy.model.PolicyStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


import java.math.BigDecimal;
import java.time.LocalDate;


@Data
public class PolicyRequest {

    @NotBlank(message = "Policy Number cannot be blank")
    private String policyNumber;

    @NotBlank(message = "Policy Type cannot be blank")
    private String policyType; // HEALTH, LIFE, AUTO, etc.

    @NotBlank(message = "Policy Name cannot be blank")
    private String policyName;

    @NotBlank(message = "Policy Description cannot be blank")
    private String description;


    @NotBlank(message = "Policy status cannot be blank")
    private PolicyStatus status;

    @NotNull
    private BigDecimal premiumAmount;

    @NotNull
    private BigDecimal coverageAmount;

    @NotNull
    private BigDecimal deductibleAmount;

    @NotNull
    private LocalDate effectiveDate;

    @NotNull
    private LocalDate expiryDate;

    @NotNull
    private LocalDate renewalDate;

    @NotBlank(message = "Policy terms cannot be blank")
    private String terms;

    @NotBlank(message = "Policy conditions cannot be blank")
    private String conditions;
}
