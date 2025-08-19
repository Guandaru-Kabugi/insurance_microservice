package com.insurance.policy.dto;

import com.insurance.policy.model.*;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PolicyHolderResponse {


    private Long policyHolderId;
    private Policy policy;
    private HolderType holderType;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String gender;
    private String nationalId;
    private Address address;
    private RelationshipType relationship;
    private LocalDate enrollmentDate;
    private LocalDate terminationDate;
    private HolderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
