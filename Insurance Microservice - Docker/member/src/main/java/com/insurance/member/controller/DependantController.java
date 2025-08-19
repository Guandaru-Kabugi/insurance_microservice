package com.insurance.member.controller;

import com.insurance.member.dto.DependantRequest;
import com.insurance.member.model.Dependant;
import com.insurance.member.service.DependantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/update-dependant")
@RequiredArgsConstructor
public class DependantController {

    private final DependantService  dependantService;

    //put-mapping
    @PutMapping("/{memberId}/{id}")
    public ResponseEntity<?> updateDependant(@RequestBody  DependantRequest dependant, @PathVariable Long memberId, @PathVariable Long id) {
        Boolean updated = dependantService.updateDependant(dependant, memberId, id);
        if (updated) {
            return ResponseEntity.ok("dependant with ID " + id + " updated");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("dependant with ID " + id + " not found");
        }
    }
}
