package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateCustomerRequest;
import com.example.berberra.com.dto.response.CustomerResponse;
import com.example.berberra.com.entity.Customer;
import com.example.berberra.com.mapper.CustomerMapper;
import com.example.berberra.com.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomerManager implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public CustomerResponse createCustomer(CreateCustomerRequest request) {

        if (customerRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Bu telefon numarası ile kayıtlı bir müşteri zaten var");
        }

        Customer customer = customerMapper.toEntity(request);

        Customer savedCustomer = customerRepository.save(customer);

        return customerMapper.toResponse(savedCustomer);
    }

        @Override
        public CustomerResponse getByPhone (String phone){
            Customer customer = customerRepository.findByPhone(phone)
                    .orElseThrow(() -> new RuntimeException
                            ("Bu telefon numarasına sahip bir müşteri bulunamadı!"));
            return customerMapper.toResponse(customer);
        }
    }
