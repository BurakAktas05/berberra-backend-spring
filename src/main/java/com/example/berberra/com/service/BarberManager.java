package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateBarberRequest;
import com.example.berberra.com.dto.response.BarberResponse;
import com.example.berberra.com.entity.Barber;
import com.example.berberra.com.mapper.BarberMapper;
import com.example.berberra.com.repository.BarberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BarberManager implements BarberService {

    private final BarberRepository barberRepository;
    private final BarberMapper barberMapper;

    @Override
    public BarberResponse createBarber(CreateBarberRequest request) {

        Barber barber = barberMapper.toEntity(request);

        Barber savedBarber = barberRepository.save(barber);

        return barberMapper.toResponse(savedBarber);
    }

    @Override
    public List<BarberResponse> getAllBarbers() {
        List<Barber> barbers = barberRepository.findAll();
        return barberMapper.toResponseList(barbers);
    }
}
