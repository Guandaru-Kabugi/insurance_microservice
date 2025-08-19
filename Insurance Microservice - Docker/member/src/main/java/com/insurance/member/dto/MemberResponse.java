package com.insurance.member.dto;

import com.insurance.member.model.Dependant;
import lombok.Data;

import java.util.List;

@Data
public class MemberResponse {

    private Long memberId;
    private String firstName;
    private String lastName;
    private String email;
    private List<DependantResponse> dependants;

}
