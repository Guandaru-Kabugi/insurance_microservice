package com.insurance.policy.feign;

import com.insurance.member.dto.MemberResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "member", url = "http://localhost:8080")
public interface PolicyFeignClient {

    @GetMapping("/api/members/{id}")
    MemberResponse findMemberById(@PathVariable Long id);
}
