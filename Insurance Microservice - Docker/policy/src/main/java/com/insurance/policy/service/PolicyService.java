package com.insurance.policy.service;

import com.insurance.member.dto.MemberResponse;
import com.insurance.policy.controller.DuplicatePolicyNameException;
import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.feign.PolicyFeignClient;
import com.insurance.policy.model.Policy;
import com.insurance.policy.repository.PolicyRepository;
import feign.FeignException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PolicyService implements PolicyManagement{
    private final PolicyRepository policyRepository;
    private final PolicyFeignClient policyFeignClient;
    private final KafkaTemplate<String, PolicyResponse> kafkaTemplate;
    @Override
    public List<PolicyResponse> getAllPolicies() {
        return policyRepository.findAll()
                .stream()
                .map(this::mapRepositoryToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<PolicyResponse> getPolicyById(Long id) {
        return policyRepository.findById(id).map(this::mapRepositoryToResponse);
    }

    //get policies belonging to a specific member
    public List<PolicyResponse> getPolicyForAMember(Long memberId) {
        //validate member
        Optional<MemberResponse> memberResponse = Optional.ofNullable(policyFeignClient.findMemberById(memberId));
        if(memberResponse.isPresent()) {
            return policyRepository.findByMemberId(memberId).stream().map(this::mapRepositoryToResponse).collect(Collectors.toList());
        }else {
            throw new EntityNotFoundException("Member not found");
        }
    }

    @Override
    public PolicyResponse createPolicy(PolicyRequest policyRequest) {

        //validate a member exists
        Optional<MemberResponse> member = Optional.ofNullable(policyFeignClient.findMemberById(policyRequest.getMemberId()));
        if(member.isPresent()){
            //assign that policy to the member during creation
            Policy policy = new Policy();
            mapRequestToRepository(policyRequest, policy);
            try{
                policyRepository.save(policy);
            }catch (DataIntegrityViolationException e){
                throw new DuplicatePolicyNameException("Policy with name '" + policy.getName() + "' already exists.");
            }

            PolicyResponse policyResponse = mapRepositoryToResponse(policy);
            //send kafka message
            kafkaTemplate.send("insurance-microservice1", policyResponse);
            log.info("Policy created successfully with id {}", policyResponse.getId());
            return policyResponse;
        }
        else {
            throw new EntityNotFoundException("No member found with id: " + policyRequest.getMemberId());
        }
    }

    @Override
    public PolicyResponse updatePolicy(Long id, PolicyRequest policyRequest) {
        return policyRepository.findById(id).map(existingPolicy -> {
            mapRequestToRepository(policyRequest, existingPolicy);
            policyRepository.save(existingPolicy);
            return mapRepositoryToResponse(existingPolicy);
        }).orElseThrow(() -> new EntityNotFoundException("Entity with id " + id + " not found!"));
    }

    @Override
    public Boolean deletePolicy(Long id) {
        if(policyRepository.existsById(id)){
            policyRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }

    //map request to repository
    private void mapRequestToRepository(PolicyRequest policyRequest, Policy  policy) {
        policy.setName(policyRequest.getName());
        policy.setMemberId(policyRequest.getMemberId());
        policy.setDescription(policyRequest.getDescription());
        policy.setPolicyType(policyRequest.getPolicyType());
        policy.setCoverageLimit(policyRequest.getCoverageLimit());
        policy.setTermInMonths(policyRequest.getTermInMonths());
    }
    //map repository to response
    public PolicyResponse mapRepositoryToResponse(Policy policy) {

        PolicyResponse newPolicyResponse = new PolicyResponse();
        newPolicyResponse.setId(policy.getId());
        newPolicyResponse.setMemberId(policy.getMemberId());
        newPolicyResponse.setName(policy.getName());
        newPolicyResponse.setDescription(policy.getDescription());
        newPolicyResponse.setPolicyType(policy.getPolicyType());
        newPolicyResponse.setCoverageLimit(policy.getCoverageLimit());
        newPolicyResponse.setTermInMonths(policy.getTermInMonths());
        newPolicyResponse.setCreatedAt(policy.getCreatedAt());
        return newPolicyResponse;
    }
}
