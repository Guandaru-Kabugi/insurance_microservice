package com.insurance.policy.controller;

import com.insurance.policy.dto.PolicyRequest;
import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.model.Policy;
import com.insurance.policy.service.PolicyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/policy")
@RequiredArgsConstructor
public class PolicyController {
    private final PolicyService policyService;

    //get 1
    @GetMapping("/{id}")
    public ResponseEntity<?> getOnePolicy(@PathVariable Long id) {
        return policyService.getPolicyById(id).map(ResponseEntity::ok).orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    //get all
    @GetMapping
    public ResponseEntity<?> getAllPolicies() {
        return new ResponseEntity<>(policyService.getAllPolicies(), HttpStatus.OK);
    }
    //get all policies for a member
    @GetMapping("/members/{memberId}")
    public ResponseEntity<?> getAllPoliciesForMember(@PathVariable Long memberId) {
        List<PolicyResponse> polices = policyService.getPolicyForAMember(memberId);
        return polices.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(polices);
    }
    //update
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePolicy(@Valid @RequestBody PolicyRequest policyRequest, @PathVariable Long id) {
        return new ResponseEntity<>(policyService.updatePolicy(id, policyRequest), HttpStatus.OK);
    }
    //create
    @PostMapping
    public ResponseEntity<?> createPolicy(@RequestBody PolicyRequest policyRequest) {
        return new ResponseEntity<>(policyService.createPolicy(policyRequest), HttpStatus.CREATED);
    }
    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePolicy(@PathVariable Long id) {
        if (policyService.deletePolicy(id)) {
            return new ResponseEntity<>("Policy with Id: " + id, HttpStatus.OK);
        }
        return ResponseEntity.notFound().build();
    }
}
