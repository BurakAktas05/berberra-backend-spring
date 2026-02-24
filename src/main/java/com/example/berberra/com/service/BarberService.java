package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateBarberRequest;
import com.example.berberra.com.dto.response.BarberResponse;

import java.util.List;

public interface BarberService {
    BarberResponse createBarber(CreateBarberRequest request);

    List<BarberResponse> getAllBarbers();
}
