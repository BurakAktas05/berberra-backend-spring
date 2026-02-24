package com.example.berberra.com.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCustomerRequest {
    private String firstName;
    private String lastName;
    private String phone;
}
