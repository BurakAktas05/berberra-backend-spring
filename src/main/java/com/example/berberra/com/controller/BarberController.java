package com.example.berberra.com.controller;


import com.example.berberra.com.dto.request.CreateBarberRequest;
import com.example.berberra.com.dto.response.BarberResponse;
import com.example.berberra.com.dto.response.CustomerResponse;
import com.example.berberra.com.service.BarberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/barbers")
@RequiredArgsConstructor
public class BarberController {

    private final BarberService barberService;

    @PostMapping
    public ResponseEntity<BarberResponse> createBarber(@RequestBody CreateBarberRequest request){
        BarberResponse response = barberService.createBarber(request);
        return  new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<BarberResponse>> getAllBarbers() {
        List<BarberResponse> response = barberService.getAllBarbers();
        return ResponseEntity.ok(response);
    }
}
