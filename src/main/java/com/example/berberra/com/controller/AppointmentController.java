package com.example.berberra.com.controller;


import com.example.berberra.com.dto.request.CreateAppointmentRequest;
import com.example.berberra.com.dto.response.AppointmentResponse;
import com.example.berberra.com.service.AppointmentService;
import com.example.berberra.com.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Frontend'in sorunsuz bağlanabilmesi için
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponse> createAppointment(@RequestBody CreateAppointmentRequest request){

        AppointmentResponse response = appointmentService.createAppointment(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/barber/{barberId}/booked-hours")
    public ResponseEntity<List<LocalDateTime>> getBookedHours(@PathVariable Long barberId){
        List<LocalDateTime> bookedHours = appointmentService.getBookedHoursByBarber(barberId);
        return ResponseEntity.ok(bookedHours);
    }
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAppointment(@PathVariable Long id,
                                                  @RequestHeader("X-Customer-Id") Long customerId){
        appointmentService.cancelAppointment(id,customerId);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<AppointmentResponse>> getCustomerAppointments(@PathVariable Long customerId) {
        return ResponseEntity.ok(appointmentService.getCustomerAppointments(customerId));
    }
    @GetMapping("/barber/{barberId}/details")
    public ResponseEntity<List<AppointmentResponse>> getBarberAppointments(@PathVariable Long barberId) {
        return ResponseEntity.ok(appointmentService.getBarberAppointments(barberId));
    }
}
