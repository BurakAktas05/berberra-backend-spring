package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateCustomerRequest;
import com.example.berberra.com.dto.response.CustomerResponse;

public interface CustomerService {
    CustomerResponse createCustomer(CreateCustomerRequest request);

    CustomerResponse getByPhone(String phone);
}
