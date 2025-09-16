package com.esaha.backend.voice_reminder.service;

import com.esaha.backend.appointment.model.Appointment;
import com.esaha.backend.appointment.model.enums.AppointmentStatus;
import com.esaha.backend.appointment.repository.AppointmentRepository;
import com.esaha.backend.voice_reminder.dto.RappelVocalDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentReminderScheduler {

    private final AppointmentRepository appointmentRepository;
    private final RappelVocalService rappelVocalService;

    @Scheduled(cron = "0 0 9 * * ?") // Every day at 9 AM
    public void createAppointmentReminders() {
        log.info("Creating appointment reminders for tomorrow...");
        
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);
        LocalDateTime startOfDay = tomorrow.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime endOfDay = tomorrow.withHour(23).withMinute(59).withSecond(59);
        
        List<Appointment> tomorrowAppointments = appointmentRepository
            .findByStatusAndDateHourBetween(AppointmentStatus.PENDING, startOfDay, endOfDay);
        
        for (Appointment appointment : tomorrowAppointments) {
            try {
                createReminderForAppointment(appointment);
            } catch (Exception e) {
                log.error("Error creating reminder for appointment {}: {}", 
                    appointment.getId(), e.getMessage());
            }
        }
        
        log.info("Created reminders for {} appointments", tomorrowAppointments.size());
    }

    private void createReminderForAppointment(Appointment appointment) {

        LocalDateTime reminderTime = appointment.getDateHour().minusDays(1).withHour(18).withMinute(0);
        
        if (reminderTime.isAfter(LocalDateTime.now())) {
            RappelVocalDTO rappelDTO = RappelVocalDTO.builder()
                .patientId(appointment.getPatient().getId())
                .appointmentId(appointment.getId())
                .dateHeure(reminderTime)
                .numeroTelephone(appointment.getPatient().getPhoneNumber())
                .maxTentatives(3)
                .build();
            
            rappelVocalService.createRappelVocal(rappelDTO);
            log.info("Created voice reminder for appointment {} at {}", 
                appointment.getId(), reminderTime);
        }
    }
}
