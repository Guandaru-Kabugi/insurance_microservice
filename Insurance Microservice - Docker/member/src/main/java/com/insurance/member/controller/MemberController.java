package com.insurance.member.controller;

import com.insurance.member.dto.MemberRequest;
import com.insurance.member.dto.MemberResponse;
import com.insurance.member.model.Member;
import com.insurance.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;

    //get all members
    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers(){
        try{
            return ResponseEntity.ok(memberService.findAllMembers());
        }catch (Exception ex){
            return ResponseEntity.badRequest().build();
        }
    }
    //to get one member

    @GetMapping("/{id}")
    public ResponseEntity<?> getMemberById(@PathVariable Long id){
        return memberService.findMemberById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Member with ID " + id + " not found")));
    }
    //to delete a member
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAMember(@PathVariable Long id){
        Boolean deleted = memberService.deleteMemberById(id);
        if(deleted){
            return ResponseEntity.ok("Member with ID " + id + " deleted");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Member with ID " + id + " not found");
        }

    }
    //update, a member
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMember(@PathVariable Long id, @RequestBody MemberRequest memberRequest){
            Boolean updatedMember = memberService.updateMember(memberRequest,id);
            if(updatedMember){
                return ResponseEntity.ok(Map.of("message", "Member with ID " + id + " updated successfully"));
            } else {
                return ResponseEntity.
                        status(HttpStatus.NOT_FOUND)
                        .body("Member with Id " + id + " not found");
            }

    }
    //Add a member
    @PostMapping
    public ResponseEntity<?> saveMember(@RequestBody MemberRequest member){
        try {
            Member newMember = memberService.saveNewMember(member);
            MemberResponse memberResponse = memberService.memberToMemberResponse(newMember);
            return new ResponseEntity<>(memberResponse, HttpStatus.CREATED);
        }catch (Exception ex){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Failed to save member", "details", ex.getMessage()));
        }
    }


}
