package com.insurance.policy.service;

import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.model.Policy;
import com.insurance.policy.repository.PolicyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
@Transactional
public class PolicyService {

    private final PolicyRepository policyRepository;

    //create a new policy

    public PolicyResponse createPolicy(PolicyRequest policyRequest) {
        try {
            Policy policy = new Policy();
            mapRequest(policyRequest, policy);
            policyRepository.save(policy);
            return mapResponse(policy);
        }catch (Exception e){
            log.error("Policy could not be created");
            throw e;
        }

    }

    //map request to repository
    private void mapRequest(PolicyRequest policyRequest, Policy policy) {
        policy.setPolicyNumber(String.valueOf(policyRequest.getPolicyNumber()));
        policy.setPolicyName(policyRequest.getPolicyName());
        policy.setPolicyType(policyRequest.getPolicyType());
        policy.setDescription(policyRequest.getDescription());
        policy.setStatus(policyRequest.getStatus());
        policy.setPremiumAmount(policyRequest.getPremiumAmount());
        policy.setCoverageAmount(policyRequest.getCoverageAmount());
        policy.setDeductibleAmount(policyRequest.getDeductibleAmount());
        policy.setEffectiveDate(policyRequest.getEffectiveDate());
        policy.setExpiryDate(policyRequest.getExpiryDate());
        policy.setRenewalDate(policyRequest.getRenewalDate());
        policy.setTerms(policyRequest.getTerms());
        policy.setConditions(policyRequest.getConditions());
    }

    //map Response
    public PolicyResponse mapResponse(Policy policy){
        PolicyResponse policyResponse = new PolicyResponse();
        policyResponse.setPolicyId(policy.getPolicyId());
        policyResponse.setPolicyNumber(policy.getPolicyNumber());
        policyResponse.setPolicyName(policy.getPolicyName());
        policyResponse.setPolicyType(policy.getPolicyType());
        policyResponse.setDescription(policy.getDescription());
        policyResponse.setStatus(policy.getStatus());
        policyResponse.setPremiumAmount(policy.getPremiumAmount());
        policyResponse.setCoverageAmount(policy.getCoverageAmount());
        policyResponse.setDeductibleAmount(policy.getDeductibleAmount());
        policyResponse.setEffectiveDate(policy.getEffectiveDate());
        policyResponse.setExpiryDate(policy.getExpiryDate());
        policyResponse.setRenewalDate(policy.getRenewalDate());
        policyResponse.setTerms(policy.getTerms());
        policyResponse.setConditions(policy.getConditions());
        policyResponse.setCreatedAt(policy.getCreatedAt());
        policyResponse.setPolicyHolders(policy.getPolicyHolders());
        return policyResponse;
    }
}
