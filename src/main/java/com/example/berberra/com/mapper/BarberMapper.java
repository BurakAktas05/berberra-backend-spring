package com.example.berberra.com.mapper;

import org.mapstruct.Mapper;
import com.example.berberra.com.dto.request.CreateBarberRequest;
import com.example.berberra.com.dto.response.BarberResponse;
import com.example.berberra.com.entity.Barber;

import java.util.List;

@Mapper(componentModel= "spring")
public interface BarberMapper {
    Barber toEntity(CreateBarberRequest request);

    BarberResponse toResponse(Barber barber);

    List<BarberResponse> toResponseList(List<Barber> barbers);
}
