package com.example.berberra.com.mapper;

import com.example.berberra.com.dto.response.AppointmentResponse;
import com.example.berberra.com.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    @Mapping(target = "customerFullName", expression = "java(appointment.getCustomer().getFirstName() + \" \" + appointment.getCustomer().getLastName())")
    @Mapping(target = "barberName", expression = "java(appointment.getBarber().getFirstName() + \" \" + appointment.getBarber().getLastName())")
    @Mapping(target = "status", expression = "java(appointment.getStatus().name())")
    AppointmentResponse toResponse(Appointment appointment);

    List<AppointmentResponse> toResponseList(List<Appointment> appointments);
}