package com.insurance.policy.dto;

import com.insurance.policy.model.PolicyType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
public class PolicyRequest {

    @NotBlank(message = "The name of the policy cannot be blank")
    private String name;

    @NotNull
    private Long memberId;

    @NotNull(message = "The policy type cannot be blank")
    private PolicyType policyType;

    @NotBlank(message = "The description of the policy cannot be blank")
    private String description;

    @Max(100000)
    private double coverageLimit;


    private int termInMonths;
}
