package com.insurance.policy.dto;

import com.insurance.policy.model.PolicyType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PolicyResponse {

    private Long id;
    private Long memberId;
    private PolicyType policyType;
    private String name;
    private String description;
    private double coverageLimit;
    private int termInMonths;
    private LocalDateTime createdAt;
}
