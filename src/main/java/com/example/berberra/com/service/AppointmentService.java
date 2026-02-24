package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateAppointmentRequest;
import com.example.berberra.com.dto.response.AppointmentResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentService {
    AppointmentResponse createAppointment(CreateAppointmentRequest request);

    void cancelAppointment(Long appointmentId,Long customerId);

    List<AppointmentResponse> getCustomerAppointments(Long customerId);

    List<LocalDateTime> getBookedHoursByBarber(Long barberId);

    List<AppointmentResponse> getBarberAppointments(Long barberId);

}
