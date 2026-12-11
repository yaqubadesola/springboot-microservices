package com.service.organization.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value =  HttpStatus.BAD_REQUEST)
public class OrganizationCodeAlreadyExistsException extends RuntimeException{
    private String code;

    public OrganizationCodeAlreadyExistsException(String code){
        super(String.format("Organization already exists with this code: %s", code));
        this.code  = code;
    }
}
