package com.insurance.policy.controller;

public class DuplicatePolicyNameException extends RuntimeException{
    public DuplicatePolicyNameException(String message){
        super(message);
    }
}
