package com.esaha.backend.voice_reminder.repository;

import com.esaha.backend.voice_reminder.model.RappelVocal;
import com.esaha.backend.voice_reminder.model.enums.RappelStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RappelVocalRepository extends JpaRepository<RappelVocal, Long> {

    List<RappelVocal> findByStatusAndDateHeureBefore(RappelStatus status, LocalDateTime dateTime);

    List<RappelVocal> findByPatientIdAndStatus(Long patientId, RappelStatus status);

    List<RappelVocal> findByAppointmentId(Long appointmentId);

    @Query("SELECT r FROM RappelVocal r WHERE r.status = :status AND r.tentatives < r.maxTentatives")
    List<RappelVocal> findFailedRemindersToRetry(@Param("status") RappelStatus status);

    @Query("SELECT r FROM RappelVocal r WHERE r.status = :status AND r.dateHeure <= :currentTime")
    List<RappelVocal> findPendingRemindersToProcess(@Param("status") RappelStatus status, @Param("currentTime") LocalDateTime currentTime);
}
