package com.insurance.member.service;

import com.insurance.member.dto.MemberRequest;
import com.insurance.member.dto.MemberResponse;
import com.insurance.member.model.Member;

import java.util.List;
import java.util.Optional;

public interface MemberInterface {
    List<MemberResponse> findAllMembers();
    Optional<?> findMemberById(Long id);
    Member saveNewMember(MemberRequest member);
    Boolean deleteMemberById(Long id);
    Boolean updateMember(MemberRequest member, Long id);
}
