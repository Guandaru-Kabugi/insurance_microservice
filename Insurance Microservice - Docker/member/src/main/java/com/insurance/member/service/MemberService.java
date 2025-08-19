package com.insurance.member.service;

import com.insurance.member.dto.DependantResponse;
import com.insurance.member.dto.MemberRequest;
import com.insurance.member.dto.MemberResponse;
import com.insurance.member.model.Dependant;
import com.insurance.member.model.Member;
import com.insurance.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemberService implements MemberInterface {
    private final MemberRepository memberRepository;

    @Override
    public List<MemberResponse> findAllMembers() {
        return memberRepository.findAll()
                .stream()
                .map(this::memberToMemberResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<?> findMemberById(Long id) {
        return memberRepository.findById(id)
                .map(this::memberToMemberResponse);
    }

    @Override
    public Member saveNewMember(MemberRequest member) {
        Member newMember = new Member();
        mapMemberRequestToMemberRepository(member, newMember);
        return memberRepository.save(newMember);
    }

    @Override
    public Boolean deleteMemberById(Long id) {
        if(memberRepository.existsById(id)){
            memberRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Boolean updateMember(MemberRequest member, Long id) {
        return memberRepository.findById(id)
                .map(existingUser -> {
                    mapMemberRequestToMemberRepository(member, existingUser);
                    memberRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    //map member request to member repository
    private void mapMemberRequestToMemberRepository(MemberRequest memberRequest, Member  member){
        member.setFirstName(memberRequest.getFirstName());
        member.setLastName(memberRequest.getLastName());
        member.setEmail(memberRequest.getEmail());
        member.setPhoneNumber(memberRequest.getPhoneNumber());
        member.setIdentificationNumber(memberRequest.getIdentificationNumber());

        if(memberRequest.getDependants() != null){
            List<Dependant> dependants = memberRequest.getDependants().stream()
                            .map(dependant -> {
                                Dependant dependantResponse = new Dependant();
                                dependantResponse.setFirstName(dependant.getFirstName());
                                dependantResponse.setLastName(dependant.getLastName());
                                dependantResponse.setEmail(dependant.getEmail());
                                dependantResponse.setIdentificationNumber(dependant.getIdentificationNumber());
                                dependantResponse.setPhone(dependant.getPhone());
                                return dependantResponse;
                            } )
            .toList();
            member.setDependants(dependants);

        }

    }


    //map member repository to member response
    public MemberResponse memberToMemberResponse(Member member){
        MemberResponse memberResponse = new MemberResponse();
        memberResponse.setMemberId(member.getId());
        memberResponse.setFirstName(member.getFirstName());
        memberResponse.setLastName(member.getLastName());
        memberResponse.setEmail(member.getEmail());

        if (member.getDependants() != null){
            List<DependantResponse> dependants = member.getDependants().stream()
                    .map(dependant -> {
                        DependantResponse dependantResponse = new DependantResponse();
                        dependantResponse.setFirstName(dependant.getFirstName());
                        dependantResponse.setLastName(dependant.getLastName());
                        dependantResponse.setEmail(dependant.getEmail());
                        dependantResponse.setId(dependant.getId());
                        return dependantResponse;
                    }).toList();
            memberResponse.setDependants(dependants);
        }

        return  memberResponse;
    }
}
