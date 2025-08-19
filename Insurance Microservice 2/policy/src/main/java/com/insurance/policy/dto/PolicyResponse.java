package com.insurance.policy.dto;

import com.insurance.policy.model.PolicyHolder;
import com.insurance.policy.model.PolicyStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PolicyResponse {

    private long policyId;
    private String policyNumber;
    private String policyType;
    private String policyName;
    private String description;
    private PolicyStatus status;
    private BigDecimal premiumAmount;
    private BigDecimal coverageAmount;
    private BigDecimal deductibleAmount;
    private LocalDate effectiveDate;
    private LocalDate expiryDate;
    private LocalDate renewalDate;
    private String terms;
    private String conditions;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<PolicyHolder> policyHolders;
}
