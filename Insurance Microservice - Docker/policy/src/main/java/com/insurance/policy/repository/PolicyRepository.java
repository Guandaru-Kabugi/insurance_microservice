package com.insurance.policy.repository;

import com.insurance.policy.dto.PolicyResponse;
import com.insurance.policy.model.Policy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {


    List<Policy> findByMemberId(Long memberId);
}
