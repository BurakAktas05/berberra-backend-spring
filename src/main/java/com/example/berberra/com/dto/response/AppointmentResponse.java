package com.example.berberra.com.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class AppointmentResponse {
    private Long id;
    private String customerFullName;
    private String barberName;
    private LocalDateTime appointmentDate;
    private String status;
}
