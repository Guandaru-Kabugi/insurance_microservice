package com.insurance.policy.service;

import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;
import java.util.Optional;

public interface PolicyManagement {

    List<PolicyResponse> getAllPolicies();
    Optional<PolicyResponse> getPolicyById(Long id);
    PolicyResponse createPolicy(PolicyRequest policyRequest);
    PolicyResponse updatePolicy(Long id, PolicyRequest policyRequest);
    Boolean deletePolicy(Long id);
}
