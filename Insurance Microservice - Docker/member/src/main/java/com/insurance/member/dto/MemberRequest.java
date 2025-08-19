package com.insurance.member.dto;

import com.insurance.member.model.Dependant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class MemberRequest {

    @Size(min = 5, max = 15)
    @NotBlank(message = "First Name Cannot be Blank")
    private String firstName;

    @Size(min = 5, max = 15)
    @NotBlank(message = "Last Name Cannot be Blank")
    private String lastName;

    @Size(min = 10, max = 20)
    @NotBlank(message = "Email cannot be empty")
    private String email;

    @Size(min = 10, max = 20)
    @NotBlank(message = "Phone Number cannot be empty")
    private String phoneNumber;

    @Size(min = 8, max = 8)
    @NotBlank(message = "Identification Number cannot be empty")
    private String identificationNumber;

    private List<DependantRequest>  dependants;
}
