package com.example.berberra.com.service;

import com.example.berberra.com.dto.request.CreateAppointmentRequest;
import com.example.berberra.com.dto.response.AppointmentResponse;
import com.example.berberra.com.entity.Appointment;
import com.example.berberra.com.entity.Barber;
import com.example.berberra.com.entity.Customer;
import com.example.berberra.com.entity.AppointmentStatus;
import com.example.berberra.com.mapper.AppointmentMapper;
import com.example.berberra.com.repository.AppointmentRepository;
import com.example.berberra.com.repository.BarberRepository;
import com.example.berberra.com.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentManager implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final BarberRepository barberRepository;

    private final AppointmentMapper appointmentMapper;

    @Override
    public AppointmentResponse createAppointment(CreateAppointmentRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Sistemde böyle bir müşteri bulunamadı"));

        Barber barber = barberRepository.findById(request.getBarberId())
                .orElseThrow(()-> new RuntimeException("Sistemde böyle bir berber bulunamadı"));

        List<AppointmentStatus> activeStatuses = Arrays.asList(AppointmentStatus.PENDING, AppointmentStatus.APPROVED);
        boolean hasActiveAppointment = appointmentRepository.existsByCustomerIdAndStatusIn(customer.getId(), activeStatuses);
        if (hasActiveAppointment) {
            throw new RuntimeException("Zaten aktif veya onaylanmış bir randevunuz var. Aynı anda iki randevu alamazsınız.");
        }

        boolean isTimeSlotTaken = appointmentRepository.existsByBarberIdAndAppointmentDateAndStatusNot(
                barber.getId(),
                request.getAppointmentDate(),
                AppointmentStatus.CANCELLED
        );
        if (isTimeSlotTaken) {
            throw new RuntimeException("Bu berberin seçilen saatte zaten aktif bir randevusu var.");
        }

        Appointment appointment = new Appointment(request.getAppointmentDate(), barber, customer);

        Appointment savedAppointment = appointmentRepository.save(appointment);

        return appointmentMapper.toResponse(savedAppointment);
    }
    @Override
    public void cancelAppointment(Long appointmentId,Long customerId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Sistemde böyle bir randevu bulunamadı!"));

        if (!appointment.getCustomer().getId().equals(customerId)) {
            // Başkasına ait bir randevuyu silmeye çalışıyor!
            throw new RuntimeException("Yetkisiz işlem: Sadece kendi randevularınızı iptal edebilirsiniz!");
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new RuntimeException("Bu randevu zaten iptal edilmiş durumda.");
        }
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new RuntimeException("Tamamlanmış bir randevu iptal edilemez.");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    @Override
    public List<AppointmentResponse> getCustomerAppointments(Long customerId) {
        List<Appointment> appointments = appointmentRepository.findByCustomerIdOrderByAppointmentDateDesc(customerId);
        return appointmentMapper.toResponseList(appointments);
    }

    @Override
    public List<LocalDateTime> getBookedHoursByBarber(Long barberId) {
        List<Appointment> appointments = appointmentRepository.findByBarberId(barberId);
        return appointments.stream()
                .filter(appointment -> appointment.getStatus() != AppointmentStatus.CANCELLED)
                .map(Appointment::getAppointmentDate)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getBarberAppointments(Long barberId) {
        List<Appointment> appointments = appointmentRepository.findByBarberIdOrderByAppointmentDateAsc(barberId);
        return appointmentMapper.toResponseList(appointments);
    }
}