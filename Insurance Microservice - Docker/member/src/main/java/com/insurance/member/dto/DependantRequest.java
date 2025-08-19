package com.insurance.member.dto;

import lombok.Data;

@Data
public class DependantRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String identificationNumber;
}
