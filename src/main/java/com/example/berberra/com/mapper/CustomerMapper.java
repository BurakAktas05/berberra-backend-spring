package com.example.berberra.com.mapper;

import com.example.berberra.com.dto.request.CreateCustomerRequest;
import com.example.berberra.com.dto.response.CustomerResponse;
import com.example.berberra.com.entity.Customer;
import org.mapstruct.Mapper;


@Mapper(componentModel= "spring")
public interface CustomerMapper {

    Customer toEntity(CreateCustomerRequest request);

    CustomerResponse toResponse(Customer customer);

}
