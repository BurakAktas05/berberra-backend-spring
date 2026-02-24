package com.example.berberra.com.repository;

import com.example.berberra.com.entity.Appointment;
import com.example.berberra.com.entity.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {


    boolean existsByCustomerIdAndStatusIn(Long customerId, List<AppointmentStatus> statuses);

    List<Appointment> findByCustomerIdOrderByAppointmentDateDesc(Long customerId);

    List<Appointment> findByBarberIdOrderByAppointmentDateAsc(Long barberId);

    List<Appointment> findByBarberId(Long barberId);

    boolean existsByBarberIdAndAppointmentDateAndStatusNot(Long id, LocalDateTime appointmentDate, AppointmentStatus appointmentStatus);
}
