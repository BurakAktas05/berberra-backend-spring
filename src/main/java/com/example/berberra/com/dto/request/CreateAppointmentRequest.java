package com.example.berberra.com.dto.request;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class CreateAppointmentRequest {
    private Long customerId;
    private Long barberId;
    private LocalDateTime appointmentDate;
}