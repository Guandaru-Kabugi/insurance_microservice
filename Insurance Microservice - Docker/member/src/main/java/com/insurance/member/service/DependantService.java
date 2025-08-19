package com.insurance.member.service;

import com.insurance.member.dto.DependantRequest;
import com.insurance.member.model.Dependant;
import com.insurance.member.repository.DependantRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DependantService {

    private final DependantRepository dependantRepository;
    private  final MemberService memberService;

    //update dependants
    public Boolean updateDependant(DependantRequest dependant, Long id, Long memberId) {
        if(memberService.findMemberById(memberId).isPresent()){
            return dependantRepository.findByIdAndMemberId(id, memberId)
                    .map(existingDependant -> {
                        mapDependantRequestToDependant(dependant, existingDependant);
                        dependantRepository.save(existingDependant);
                        return true;
                    }).orElse(false);

        }else {
            return false;
        }
    }

    private void mapDependantRequestToDependant(DependantRequest dependantRequest, Dependant dependant1) {
        dependant1.setPhone(dependantRequest.getPhone());
        dependant1.setFirstName(dependantRequest.getFirstName());
        dependant1.setLastName(dependantRequest.getLastName());
        dependant1.setEmail(dependantRequest.getEmail());
        dependant1.setIdentificationNumber(dependantRequest.getIdentificationNumber());
    }
}
