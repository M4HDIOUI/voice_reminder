package com.esaha.backend.voice_reminder.service;

import com.esaha.backend.voice_reminder.dto.RappelVocalDTO;
import com.esaha.backend.voice_reminder.model.RappelVocal;
import com.esaha.backend.voice_reminder.repository.RappelVocalRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RappelVocalServiceImpl implements RappelVocalService {

    private final RappelVocalRepository rappelVocalRepository;

    @Override
    @Transactional
    public RappelVocal createRappelVocal(RappelVocalDTO rappelVocalDTO) {
        log.info("Creating voice reminder for patient: {}", rappelVocalDTO.getPatientId());
        
        RappelVocal rappelVocal = RappelVocal.builder()
                .patient(com.esaha.backend.administration.model.Patient.builder()
                    .id(rappelVocalDTO.getPatientId()).build())
                .dateHeure(rappelVocalDTO.getDateHeure())
                .numeroTelephone(rappelVocalDTO.getNumeroTelephone())
                .maxTentatives(rappelVocalDTO.getMaxTentatives() != null ? 
                    rappelVocalDTO.getMaxTentatives() : 3)
                .build();

        return rappelVocalRepository.save(rappelVocal);
    }

    @Override
    public List<RappelVocal> getPendingReminders() {
        return rappelVocalRepository.findPendingRemindersToProcess(
            com.esaha.backend.voice_reminder.model.enums.RappelStatus.PENDING, 
            java.time.LocalDateTime.now());
    }

    @Override
    public void processPendingReminders() {
        log.info("Processing pending voice reminders...");
        // Implementation will be added later
    }

    @Override
    public void processReminder(RappelVocal rappelVocal) {
        log.info("Processing reminder: {}", rappelVocal.getId());
        // Implementation will be added later
    }

    @Override
    public void updateReminderStatus(Long id, String status, String reason) {
        log.info("Updating reminder {} status to: {}", id, status);
        // Implementation will be added later
    }

    @Override
    public List<RappelVocal> getPatientReminders(Long patientId) {
        return rappelVocalRepository.findByPatientIdAndStatus(patientId, 
            com.esaha.backend.voice_reminder.model.enums.RappelStatus.PENDING);
    }

    @Override
    public void retryFailedReminders() {
        log.info("Retrying failed voice reminders...");
        // Implementation will be added later
    }
}
